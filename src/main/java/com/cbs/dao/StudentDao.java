package com.cbs.dao;

import com.cbs.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentDao {
    void insert(Student student);
    Optional<Student> findById(String id);
    Optional<Student> findByEmail(String email);
    void update(Student student);
    List<Student> searchByEmailOrName(String query);
}
