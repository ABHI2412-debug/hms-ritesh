package com.hospital.appointment.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "appointments")
public record Appointment(
    @Id String mongoId,
    int id,
    int patientId,
    int doctorId,
    String scheduledAt) {

  public Appointment(int id, int patientId, int doctorId, String scheduledAt) {
    this(null, id, patientId, doctorId, scheduledAt);
  }
}
