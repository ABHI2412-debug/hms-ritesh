package com.hospital.patient.controller;

import com.hospital.patient.model.Patient;
import com.hospital.patient.model.PatientRequest;
import com.hospital.patient.repository.PatientRepository;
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
@RequestMapping("/api/patients")
public class PatientController {

  private final PatientRepository repository;

  public PatientController(PatientRepository repository) {
    this.repository = repository;
  }

  @GetMapping
  public List<Patient> list() {
    return repository.findAll();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Patient> get(@PathVariable int id) {
    return repository.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<Patient> create(@Valid @RequestBody PatientRequest request) {
    Patient created = repository.save(
        request.name(), request.age(), request.gender(), request.contact());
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
