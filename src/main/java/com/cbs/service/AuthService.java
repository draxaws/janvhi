package com.cbs.service;

import com.cbs.dao.StudentDao;
import com.cbs.dao.jdbc.JdbcStudentDao;
import com.cbs.model.Student;
import org.mindrot.jbcrypt.BCrypt;

import java.util.UUID;

public class AuthService {
    private final StudentDao studentDao = new JdbcStudentDao();

    public String register(String name, String email, String phone, String password) {
        if (name.isBlank() || email.isBlank() || phone.isBlank() || password.isBlank()) {
            throw new IllegalArgumentException("All fields are required");
        }
        if (studentDao.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }
        String id = UUID.randomUUID().toString();
        String hash = BCrypt.hashpw(password, BCrypt.gensalt());
        Student s = new Student(id, name, email, phone, hash);
        studentDao.insert(s);
        return id;
    }

    public String login(String email, String password) {
        Student s = studentDao.findByEmail(email).orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        if (!BCrypt.checkpw(password, s.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        return s.getId();
    }
}
