package com.campus.express.service;

import com.campus.express.entity.Express;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface ExpressService {

    Express saveExpress(Express express);

    Express updateExpress(Express express);

    Express findById(Long id);

    Express findByExpressNo(String expressNo);

    List<Express> findAll();

    List<Express> findByStatus(String status);

    List<Express> searchByKeyword(String keyword);

    boolean deleteExpress(Long id);

    Express inboundExpress(Express express);

    Express outboundExpress(String expressNo, String pickupCode);

    Express verifyPickup(String expressNo, String pickupCode);

    List<Express> getOverdueExpress(int hours);

    Map<String, Object> getStatistics();

    long countPending();

    long countPicked();

    long countTodayInbound();

    long countTodayOutbound();
}
