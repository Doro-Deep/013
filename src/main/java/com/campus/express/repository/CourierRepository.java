package com.campus.express.repository;

import com.campus.express.entity.Courier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourierRepository extends JpaRepository<Courier, Long> {

    Optional<Courier> findByCourierNo(String courierNo);

    Optional<Courier> findByPhone(String phone);

    List<Courier> findByStatus(String status);

    List<Courier> findByExpressCompany(String expressCompany);

    boolean existsByCourierNo(String courierNo);

    @Query("SELECT c FROM Courier c WHERE c.name LIKE %:keyword% OR c.phone LIKE %:keyword% OR c.courierNo LIKE %:keyword%")
    List<Courier> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT c FROM Courier c WHERE c.name LIKE %:keyword% OR c.phone LIKE %:keyword% OR c.courierNo LIKE %:keyword%")
    Page<Courier> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
