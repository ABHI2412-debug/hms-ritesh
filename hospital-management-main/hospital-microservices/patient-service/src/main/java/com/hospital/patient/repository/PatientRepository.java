package com.hospital.patient.repository;

import com.hospital.patient.model.Patient;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

@Repository
public class PatientRepository {

  private final MongoTemplate mongo;

  public PatientRepository(MongoTemplate mongo) {
    this.mongo = mongo;
  }

  public List<Patient> findAll() {
    return mongo.find(new Query().with(Sort.by(Sort.Direction.ASC, "id")), Patient.class);
  }

  public Optional<Patient> findById(int id) {
    return Optional.ofNullable(
        mongo.findOne(Query.query(Criteria.where("id").is(id)), Patient.class));
  }

  public Patient save(String name, int age, String gender, String contact) {
    int id = nextId();
    Patient patient = new Patient(id, name, age, gender, contact);
    mongo.save(patient);
    return patient;
  }

  public boolean deleteById(int id) {
    return mongo.remove(Query.query(Criteria.where("id").is(id)), Patient.class).getDeletedCount() > 0;
  }

  private int nextId() {
    Patient last = mongo.findOne(
        new Query().with(Sort.by(Sort.Direction.DESC, "id")).limit(1), Patient.class);
    return last == null ? 1 : last.id() + 1;
  }
}
