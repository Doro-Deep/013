package com.campus.express.controller;

import com.campus.express.common.PageResult;
import com.campus.express.common.Result;
import com.campus.express.dto.StudentDTO;
import com.campus.express.entity.Student;
import com.campus.express.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/list")
    public Result<List<Student>> listStudent() {
        List<Student> list = studentService.findAll();
        return Result.success(list);
    }

    @GetMapping("/page")
    public Result<PageResult<Student>> listStudentWithPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<Student> page = studentService.findAllWithPage(pageNum, pageSize);
        return Result.success(page);
    }

    @GetMapping("/find/{id}")
    public Result<Student> findStudentById(@PathVariable Long id) {
        Student student = studentService.findById(id);
        if (student != null) {
            return Result.success(student);
        }
        return Result.notFound("学生不存在");
    }

    @GetMapping("/search")
    public Result<List<Student>> searchStudent(@RequestParam(required = false) String keyword) {
        List<Student> list = studentService.searchByKeyword(keyword);
        return Result.success(list);
    }

    @GetMapping("/search/page")
    public Result<PageResult<Student>> searchStudentWithPage(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<Student> page = studentService.searchByKeywordWithPage(keyword, pageNum, pageSize);
        return Result.success(page);
    }

    @PostMapping("/save")
    public Result<Student> saveStudent(@Validated @RequestBody StudentDTO dto) {
        Student savedStudent = studentService.saveStudent(dto);
        return Result.success("保存成功", savedStudent);
    }

    @PutMapping("/update")
    public Result<Student> updateStudent(@Validated @RequestBody StudentDTO dto) {
        if (dto.getId() == null) {
            return Result.badRequest("ID不能为空");
        }
        Student updatedStudent = studentService.updateStudent(dto);
        return Result.success("更新成功", updatedStudent);
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteStudent(@PathVariable Long id) {
        boolean success = studentService.deleteStudent(id);
        if (success) {
            return Result.success();
        }
        return Result.notFound("学生不存在");
    }
}
