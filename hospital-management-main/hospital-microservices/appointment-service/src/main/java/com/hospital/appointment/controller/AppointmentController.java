package com.hospital.appointment.controller;

import com.hospital.appointment.model.AppointmentRequest;
import com.hospital.appointment.model.AppointmentView;
import com.hospital.appointment.service.AppointmentService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

  private final AppointmentService service;

  public AppointmentController(AppointmentService service) {
    this.service = service;
  }

  @GetMapping
  public List<AppointmentView> list() {
    return service.listViews();
  }

  @PostMapping
  public ResponseEntity<AppointmentView> create(@Valid @RequestBody AppointmentRequest request) {
    AppointmentView created = service.create(
        request.patientId(), request.doctorId(), request.scheduledAt());
    return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {
    if (!service.delete(id)) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(Map.of("deleted", true, "id", id));
  }
}
