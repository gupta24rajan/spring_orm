package com.spring.Orm;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.spring.Orm.dao.StudentDao;
import com.spring.Orm.entities.Student;

public class App {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(JpaConfig.class);

        StudentDao studentDao = context.getBean(StudentDao.class);

        // Insert
        Student s = new Student(104, "Anand", "Delhi");
        studentDao.insert(s);
        System.out.println("Inserted!");

        // Fetch
        System.out.println(studentDao.getStudent(101));

        // Update
        s.setStudentCity("rishikesh");
        studentDao.update(s);
        
        // Fetch All query
        List<Student> allStudents = studentDao.getAllStudents();
        for (Student st : allStudents) {
            System.out.println(st);
        }

        // Delete
      //studentDao.delete(101);

        context.close();
    }
}
