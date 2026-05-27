package com.hospital.doctor.controller;

import com.hospital.doctor.model.Doctor;
import com.hospital.doctor.model.DoctorRequest;
import com.hospital.doctor.repository.DoctorRepository;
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
@RequestMapping("/api/doctors")
public class DoctorController {

  private final DoctorRepository repository;

  public DoctorController(DoctorRepository repository) {
    this.repository = repository;
  }

  @GetMapping
  public List<Doctor> list() {
    return repository.findAll();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Doctor> get(@PathVariable int id) {
    return repository.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<Doctor> create(@Valid @RequestBody DoctorRequest request) {
    Doctor created = repository.save(
        request.name(), request.specialization(), request.contact());
    return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Map<String, Object>> delete(@PathVariable int id) {
    if (!repository.deleteById(id)) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(Map.of("deleted", true, "id", id));
  }
}
