package com.spring.Orm.dao;

import java.util.List;
import com.spring.Orm.entities.Student;

public interface StudentDao {
    int insert(Student student);
    Student getStudent(int studentId);
    List<Student> getAllStudents();
    void update(Student student);
    void delete(int studentId);
}
