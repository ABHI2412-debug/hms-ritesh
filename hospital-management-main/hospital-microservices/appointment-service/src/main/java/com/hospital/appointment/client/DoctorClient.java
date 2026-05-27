package com.hospital.appointment.client;

import java.util.Map;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "DOCTOR-SERVICE")
public interface DoctorClient {

  @GetMapping("/api/doctors/{id}")
  Map<String, Object> getDoctor(@PathVariable("id") int id);
}
