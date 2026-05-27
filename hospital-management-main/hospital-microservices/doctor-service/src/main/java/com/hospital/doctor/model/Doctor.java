package com.hospital.doctor.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "doctors")
public record Doctor(
    @Id String mongoId,
    int id,
    String name,
    String specialization,
    String contact) {

  public Doctor(int id, String name, String specialization, String contact) {
    this(null, id, name, specialization, contact);
  }
}
