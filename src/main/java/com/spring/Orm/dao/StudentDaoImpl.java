package com.spring.Orm.dao;

import java.util.List;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.spring.Orm.entities.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
@Transactional
public class StudentDaoImpl implements StudentDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public int insert(Student student) {
        entityManager.persist(student);
        return 1;
    }

    @Override
    public Student getStudent(int studentId) {
        return entityManager.find(Student.class, studentId);
    }

    @Override
    public List<Student> getAllStudents() {
        return entityManager.createQuery("FROM Student", Student.class).getResultList();
    }

    @Override
    public void update(Student student) {
        entityManager.merge(student);
    }

    @Override
    public void delete(int studentId) {
        Student s = entityManager.find(Student.class, studentId);
        if (s != null) {
            entityManager.remove(s);
        }
    }
}
