package com.ioc.training.studentmanagement.repository;

import com.ioc.training.studentmanagement.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface StudentRepository extends MongoRepository<Student, String> {
    List<Student> findByNameContainingIgnoreCase(String name);
}
