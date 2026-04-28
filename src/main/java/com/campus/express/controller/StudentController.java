package com.campus.express.controller;

import com.campus.express.entity.Student;
import com.campus.express.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/list")
    public Map<String, Object> listStudent() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Student> list = studentService.findAll();
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", list);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/find/{id}")
    public Map<String, Object> findStudentById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Student student = studentService.findById(id);
            if (student != null) {
                result.put("code", 200);
                result.put("message", "success");
                result.put("data", student);
            } else {
                result.put("code", 404);
                result.put("message", "学生不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/search")
    public Map<String, Object> searchStudent(@RequestParam(required = false) String keyword) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Student> list = studentService.searchByKeyword(keyword);
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", list);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @PostMapping("/save")
    public Map<String, Object> saveStudent(@RequestBody Student student) {
        Map<String, Object> result = new HashMap<>();
        try {
            Student savedStudent = studentService.saveStudent(student);
            result.put("code", 200);
            result.put("message", "保存成功");
            result.put("data", savedStudent);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @PutMapping("/update")
    public Map<String, Object> updateStudent(@RequestBody Student student) {
        Map<String, Object> result = new HashMap<>();
        try {
            Student updatedStudent = studentService.updateStudent(student);
            if (updatedStudent != null) {
                result.put("code", 200);
                result.put("message", "更新成功");
                result.put("data", updatedStudent);
            } else {
                result.put("code", 404);
                result.put("message", "学生不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteStudent(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = studentService.deleteStudent(id);
            if (success) {
                result.put("code", 200);
                result.put("message", "删除成功");
            } else {
                result.put("code", 404);
                result.put("message", "学生不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }
}
