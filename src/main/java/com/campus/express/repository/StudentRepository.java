package com.campus.express.repository;

import com.campus.express.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentNo(String studentNo);

    Optional<Student> findByPhone(String phone);

    List<Student> findByStatus(String status);

    List<Student> findByDormitory(String dormitory);

    @Query("SELECT s FROM Student s WHERE s.name LIKE %:keyword% OR s.phone LIKE %:keyword% OR s.studentNo LIKE %:keyword%")
    List<Student> searchByKeyword(@Param("keyword") String keyword);
}
