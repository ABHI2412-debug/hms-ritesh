package com.hospital.appointment.repository;

import com.hospital.appointment.model.Appointment;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

@Repository
public class AppointmentRepository {

  private final MongoTemplate mongo;

  public AppointmentRepository(MongoTemplate mongo) {
    this.mongo = mongo;
  }

  public List<Appointment> findAll() {
    return mongo.find(new Query().with(Sort.by(Sort.Direction.ASC, "id")), Appointment.class);
  }

  public Optional<Appointment> findById(int id) {
    return Optional.ofNullable(
        mongo.findOne(Query.query(Criteria.where("id").is(id)), Appointment.class));
  }

  public Appointment save(int patientId, int doctorId, String scheduledAt) {
    int id = nextId();
    Appointment appointment = new Appointment(id, patientId, doctorId, scheduledAt);
    mongo.save(appointment);
    return appointment;
  }

  public boolean deleteById(int id) {
    return mongo.remove(Query.query(Criteria.where("id").is(id)), Appointment.class).getDeletedCount() > 0;
  }

  private int nextId() {
    Appointment last = mongo.findOne(
        new Query().with(Sort.by(Sort.Direction.DESC, "id")).limit(1), Appointment.class);
    return last == null ? 1 : last.id() + 1;
  }
}
