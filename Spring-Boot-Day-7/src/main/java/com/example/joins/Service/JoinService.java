package com.example.joins.Service;

import com.example.joins.Model.Department;
import com.example.joins.Model.JoinResultDTO;
import com.example.joins.Model.Student;
import com.example.joins.Repository.DepartmentRepository;
import com.example.joins.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.*;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JoinService {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final MongoTemplate mongoTemplate;

    public Student addStudent(Student student) { return studentRepository.save(student); }
    public Department addDepartment(Department department) { return departmentRepository.save(department); }
    public List<Student> getAllStudents() { return studentRepository.findAll(); }
    public List<Department> getAllDepartments() { return departmentRepository.findAll(); }

    // INNER JOIN — only students that have a matching department
    public List<JoinResultDTO> innerJoin() {
        Aggregation agg = Aggregation.newAggregation(
            LookupOperation.newLookup()
                .from("departments").localField("departmentId").foreignField("_id").as("department"),
            Aggregation.match(Criteria.where("department").not().size(0))
        );
        return mongoTemplate.aggregate(agg, "students", JoinResultDTO.class).getMappedResults();
    }

    // LEFT JOIN — all students with department info (empty array if no dept)
    public List<JoinResultDTO> leftJoin() {
        Aggregation agg = Aggregation.newAggregation(
            LookupOperation.newLookup()
                .from("departments").localField("departmentId").foreignField("_id").as("department")
        );
        return mongoTemplate.aggregate(agg, "students", JoinResultDTO.class).getMappedResults();
    }

    // RIGHT JOIN — all departments with their students
    public List<JoinResultDTO> rightJoin() {
        Aggregation agg = Aggregation.newAggregation(
            LookupOperation.newLookup()
                .from("students").localField("_id").foreignField("departmentId").as("students")
        );
        return mongoTemplate.aggregate(agg, "departments", JoinResultDTO.class).getMappedResults();
    }

    // LEFT EXCLUDING JOIN — students with NO department
    public List<JoinResultDTO> leftExcludingJoin() {
        Aggregation agg = Aggregation.newAggregation(
            LookupOperation.newLookup()
                .from("departments").localField("departmentId").foreignField("_id").as("department"),
            Aggregation.match(Criteria.where("department").size(0))
        );
        return mongoTemplate.aggregate(agg, "students", JoinResultDTO.class).getMappedResults();
    }

    // CROSS JOIN — every student combined with every department
    public List<JoinResultDTO> crossJoin() {
        Aggregation crossAgg = Aggregation.newAggregation(
            context -> new org.bson.Document("$lookup",
                new org.bson.Document("from", "departments")
                    .append("pipeline", java.util.List.of())
                    .append("as", "department"))
        );
        return mongoTemplate.aggregate(crossAgg, "students", JoinResultDTO.class).getMappedResults();
    }
}
