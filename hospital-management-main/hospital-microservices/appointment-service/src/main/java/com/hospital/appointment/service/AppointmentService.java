package com.hospital.appointment.service;

import com.hospital.appointment.client.DoctorClient;
import com.hospital.appointment.client.PatientClient;
import com.hospital.appointment.model.Appointment;
import com.hospital.appointment.model.AppointmentView;
import com.hospital.appointment.repository.AppointmentRepository;
import feign.FeignException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AppointmentService {

  private final AppointmentRepository repository;
  private final PatientClient patientClient;
  private final DoctorClient doctorClient;

  public AppointmentService(
      AppointmentRepository repository,
      PatientClient patientClient,
      DoctorClient doctorClient) {
    this.repository = repository;
    this.patientClient = patientClient;
    this.doctorClient = doctorClient;
  }

  public List<AppointmentView> listViews() {
    List<AppointmentView> views = new ArrayList<>();
    for (Appointment appointment : repository.findAll()) {
      views.add(toView(appointment));
    }
    return views;
  }

  public AppointmentView create(int patientId, int doctorId, String scheduledAt) {
    validatePatient(patientId);
    validateDoctor(doctorId);
    return toView(repository.save(patientId, doctorId, scheduledAt));
  }

  public boolean delete(int id) {
    return repository.deleteById(id);
  }

  private void validatePatient(int patientId) {
    try {
      patientClient.getPatient(patientId);
    } catch (FeignException.NotFound e) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Patient not found: " + patientId);
    } catch (FeignException e) {
      throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Patient service unavailable");
    }
  }

  private void validateDoctor(int doctorId) {
    try {
      doctorClient.getDoctor(doctorId);
    } catch (FeignException.NotFound e) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Doctor not found: " + doctorId);
    } catch (FeignException e) {
      throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Doctor service unavailable");
    }
  }

  private AppointmentView toView(Appointment appointment) {
    String patientName = lookupName(patientClient.getPatient(appointment.patientId()), "name");
    String doctorName = lookupName(doctorClient.getDoctor(appointment.doctorId()), "name");
    return new AppointmentView(
        appointment.id(),
        appointment.patientId(),
        patientName,
        appointment.doctorId(),
        doctorName,
        appointment.scheduledAt());
  }

  private String lookupName(Map<String, Object> entity, String field) {
    if (entity == null) {
      return "";
    }
    Object value = entity.get(field);
    return value == null ? "" : value.toString();
  }
}
