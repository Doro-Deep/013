package com.campus.express.service;

import com.campus.express.common.PageResult;
import com.campus.express.dto.StudentDTO;
import com.campus.express.entity.Student;

import java.util.List;

public interface StudentService {

    Student saveStudent(Student student);

    Student saveStudent(StudentDTO dto);

    Student updateStudent(Student student);

    Student updateStudent(StudentDTO dto);

    Student findById(Long id);

    Student findByStudentNo(String studentNo);

    Student findByPhone(String phone);

    List<Student> findAll();

    PageResult<Student> findAllWithPage(int pageNum, int pageSize);

    List<Student> searchByKeyword(String keyword);

    PageResult<Student> searchByKeywordWithPage(String keyword, int pageNum, int pageSize);

    boolean deleteStudent(Long id);
}
