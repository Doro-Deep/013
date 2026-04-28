package com.campus.express.service.impl;

import com.campus.express.common.PageResult;
import com.campus.express.dto.StudentDTO;
import com.campus.express.entity.Student;
import com.campus.express.exception.BusinessException;
import com.campus.express.repository.StudentRepository;
import com.campus.express.service.StudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student saveStudent(Student student) {
        if (student.getStudentNo() == null || student.getStudentNo().trim().isEmpty()) {
            throw BusinessException.paramError("学号不能为空");
        }
        if (studentRepository.existsByStudentNo(student.getStudentNo())) {
            throw BusinessException.of("学号已存在");
        }
        if (student.getStatus() == null || student.getStatus().isEmpty()) {
            student.setStatus("正常");
        }
        return studentRepository.save(student);
    }

    @Override
    public Student saveStudent(StudentDTO dto) {
        if (studentRepository.existsByStudentNo(dto.getStudentNo())) {
            throw BusinessException.of("学号已存在");
        }
        Student student = new Student();
        BeanUtils.copyProperties(dto, student);
        if (student.getStatus() == null || student.getStatus().isEmpty()) {
            student.setStatus("正常");
        }
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Student student) {
        Optional<Student> existingStudent = studentRepository.findById(student.getId());
        if (!existingStudent.isPresent()) {
            throw BusinessException.notFound("学生不存在");
        }
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(StudentDTO dto) {
        Optional<Student> existingOpt = studentRepository.findById(dto.getId());
        if (!existingOpt.isPresent()) {
            throw BusinessException.notFound("学生不存在");
        }
        Student student = existingOpt.get();
        if (dto.getStudentNo() != null && !dto.getStudentNo().equals(student.getStudentNo())) {
            if (studentRepository.existsByStudentNo(dto.getStudentNo())) {
                throw BusinessException.of("学号已存在");
            }
            student.setStudentNo(dto.getStudentNo());
        }
        if (dto.getName() != null) {
            student.setName(dto.getName());
        }
        if (dto.getPhone() != null) {
            student.setPhone(dto.getPhone());
        }
        if (dto.getDormitory() != null) {
            student.setDormitory(dto.getDormitory());
        }
        if (dto.getMajor() != null) {
            student.setMajor(dto.getMajor());
        }
        if (dto.getGrade() != null) {
            student.setGrade(dto.getGrade());
        }
        if (dto.getStatus() != null) {
            student.setStatus(dto.getStatus());
        }
        return studentRepository.save(student);
    }

    @Override
    public Student findById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public Student findByStudentNo(String studentNo) {
        return studentRepository.findByStudentNo(studentNo).orElse(null);
    }

    @Override
    public Student findByPhone(String phone) {
        return studentRepository.findByPhone(phone).orElse(null);
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public PageResult<Student> findAllWithPage(int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1 || pageSize > 100) {
            pageSize = 10;
        }
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Page<Student> page = studentRepository.findAll(pageable);
        return PageResult.of(page);
    }

    @Override
    public List<Student> searchByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return studentRepository.findAll();
        }
        return studentRepository.searchByKeyword(keyword);
    }

    @Override
    public PageResult<Student> searchByKeywordWithPage(String keyword, int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1 || pageSize > 100) {
            pageSize = 10;
        }
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Page<Student> page;
        if (keyword == null || keyword.trim().isEmpty()) {
            page = studentRepository.findAll(pageable);
        } else {
            page = studentRepository.searchByKeyword(keyword, pageable);
        }
        return PageResult.of(page);
    }

    @Override
    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
