package com.hospital.appointment.client;

import java.util.Map;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "PATIENT-SERVICE")
public interface PatientClient {

  @GetMapping("/api/patients/{id}")
  Map<String, Object> getPatient(@PathVariable("id") int id);
}
