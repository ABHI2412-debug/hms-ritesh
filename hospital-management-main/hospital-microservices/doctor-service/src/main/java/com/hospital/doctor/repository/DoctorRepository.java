package com.hospital.doctor.repository;

import com.hospital.doctor.model.Doctor;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

@Repository
public class DoctorRepository {

  private final MongoTemplate mongo;

  public DoctorRepository(MongoTemplate mongo) {
    this.mongo = mongo;
  }

  public List<Doctor> findAll() {
    return mongo.find(new Query().with(Sort.by(Sort.Direction.ASC, "id")), Doctor.class);
  }

  public Optional<Doctor> findById(int id) {
    return Optional.ofNullable(
        mongo.findOne(Query.query(Criteria.where("id").is(id)), Doctor.class));
  }

  public Doctor save(String name, String specialization, String contact) {
    int id = nextId();
    Doctor doctor = new Doctor(id, name, specialization, contact);
    mongo.save(doctor);
    return doctor;
  }

  public boolean deleteById(int id) {
    return mongo.remove(Query.query(Criteria.where("id").is(id)), Doctor.class).getDeletedCount() > 0;
  }

  private int nextId() {
    Doctor last = mongo.findOne(
        new Query().with(Sort.by(Sort.Direction.DESC, "id")).limit(1), Doctor.class);
    return last == null ? 1 : last.id() + 1;
  }
}
