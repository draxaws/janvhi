package com.cbs.service;

import com.cbs.dao.StudentDao;
import com.cbs.dao.jdbc.JdbcStudentDao;
import com.cbs.model.Student;

public class StudentService {
    private final StudentDao studentDao = new JdbcStudentDao();

    public Student getById(String id) {
        return studentDao.findById(id).orElse(null);
    }

    public void updateName(String id, String newName) {
        Student s = getById(id);
        if (s == null) return;
        if (newName == null || newName.isBlank()) return;
        s.setName(newName);
        studentDao.update(s);
    }

    public void updatePhone(String id, String newPhone) {
        Student s = getById(id);
        if (s == null) return;
        if (newPhone == null || newPhone.isBlank()) return;
        s.setPhone(newPhone);
        studentDao.update(s);
    }
}
