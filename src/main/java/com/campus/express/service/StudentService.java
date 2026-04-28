package com.campus.express.service;

import com.campus.express.entity.Student;

import java.util.List;

public interface StudentService {

    Student saveStudent(Student student);

    Student updateStudent(Student student);

    Student findById(Long id);

    Student findByStudentNo(String studentNo);

    Student findByPhone(String phone);

    List<Student> findAll();

    List<Student> searchByKeyword(String keyword);

    boolean deleteStudent(Long id);
}
