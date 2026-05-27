package com.hospital.patient.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "patients")
public record Patient(
    @Id String mongoId,
    int id,
    String name,
    int age,
    String gender,
    String contact) {

  public Patient(int id, String name, int age, String gender, String contact) {
    this(null, id, name, age, gender, contact);
  }
}
