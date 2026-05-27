package com.hospital.appointment.model;

public record AppointmentView(
    int id,
    int patientId,
    String patientName,
    int doctorId,
    String doctorName,
    String scheduledAt) {
}
