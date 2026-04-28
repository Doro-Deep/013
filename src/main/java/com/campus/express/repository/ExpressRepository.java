package com.campus.express.repository;

import com.campus.express.entity.Express;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ExpressRepository extends JpaRepository<Express, Long> {

    Optional<Express> findByExpressNo(String expressNo);

    List<Express> findByStatus(String status);

    Page<Express> findByStatus(String status, Pageable pageable);

    List<Express> findByReceiverName(String receiverName);

    List<Express> findByReceiverPhone(String receiverPhone);

    List<Express> findByPickupCode(String pickupCode);

    List<Express> findByExpressCompany(String expressCompany);

    @Query("SELECT e FROM Express e WHERE e.expressNo LIKE %:keyword% OR e.receiverName LIKE %:keyword% OR e.receiverPhone LIKE %:keyword%")
    List<Express> searchByKeyword(@Param("keyword") String keyword);

    @Query("SELECT e FROM Express e WHERE e.expressNo LIKE %:keyword% OR e.receiverName LIKE %:keyword% OR e.receiverPhone LIKE %:keyword%")
    Page<Express> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT e FROM Express e WHERE e.inboundTime < :time AND e.status = '待取件'")
    List<Express> findOverdueExpress(@Param("time") LocalDateTime time);

    @Query("SELECT e FROM Express e WHERE e.inboundTime < :time AND e.status = '待取件'")
    Page<Express> findOverdueExpress(@Param("time") LocalDateTime time, Pageable pageable);

    @Query("SELECT e FROM Express e WHERE e.inboundTime >= :startTime AND e.inboundTime <= :endTime")
    List<Express> findByInboundTimeBetween(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    @Query("SELECT e FROM Express e WHERE e.outboundTime >= :startTime AND e.outboundTime <= :endTime")
    List<Express> findByOutboundTimeBetween(@Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    long countByStatus(String status);

    boolean existsByExpressNo(String expressNo);
}
