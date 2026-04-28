package com.campus.express.service;

import com.campus.express.common.PageResult;
import com.campus.express.dto.CourierDTO;
import com.campus.express.entity.Courier;

import java.util.List;

public interface CourierService {

    Courier saveCourier(Courier courier);

    Courier saveCourier(CourierDTO dto);

    Courier updateCourier(Courier courier);

    Courier updateCourier(CourierDTO dto);

    Courier findById(Long id);

    Courier findByCourierNo(String courierNo);

    Courier findByPhone(String phone);

    List<Courier> findAll();

    PageResult<Courier> findAllWithPage(int pageNum, int pageSize);

    List<Courier> searchByKeyword(String keyword);

    PageResult<Courier> searchByKeywordWithPage(String keyword, int pageNum, int pageSize);

    boolean deleteCourier(Long id);
}
