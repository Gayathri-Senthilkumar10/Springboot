package com.example.restapi.service;

import com.example.restapi.Student;
import com.example.restapi.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    // POST
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    // GET ALL
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // GET BY ID
    public Optional<Student> getStudentById(int id) {
        return repository.findById(id);
    }

    // UPDATE
    public Student updateStudent(Student student) {
        return repository.save(student);
    }

    // DELETE
    public String deleteStudent(int id) {
        repository.deleteById(id);
        return "Student deleted successfully";
    }
}