package com.campus.express.service;

import com.campus.express.common.PageResult;
import com.campus.express.dto.ExpressInboundDTO;
import com.campus.express.dto.ExpressUpdateDTO;
import com.campus.express.dto.PickupDTO;
import com.campus.express.entity.Express;

import java.util.List;
import java.util.Map;

public interface ExpressService {

    Express saveExpress(Express express);

    Express updateExpress(Express express);

    Express findById(Long id);

    Express findByExpressNo(String expressNo);

    List<Express> findAll();

    PageResult<Express> findAllWithPage(int pageNum, int pageSize);

    List<Express> findByStatus(String status);

    PageResult<Express> findByStatusWithPage(String status, int pageNum, int pageSize);

    List<Express> searchByKeyword(String keyword);

    PageResult<Express> searchByKeywordWithPage(String keyword, int pageNum, int pageSize);

    boolean deleteExpress(Long id);

    Express inboundExpress(Express express);

    Express inboundExpress(ExpressInboundDTO dto);

    Express outboundExpress(String expressNo, String pickupCode);

    Express outboundExpress(PickupDTO dto);

    Express verifyPickup(String expressNo, String pickupCode);

    Express verifyPickup(PickupDTO dto);

    Express updateExpress(ExpressUpdateDTO dto);

    List<Express> getOverdueExpress(int hours);

    PageResult<Express> getOverdueExpressWithPage(int hours, int pageNum, int pageSize);

    Map<String, Object> getStatistics();

    long countPending();

    long countPicked();

    long countTodayInbound();

    long countTodayOutbound();
}
