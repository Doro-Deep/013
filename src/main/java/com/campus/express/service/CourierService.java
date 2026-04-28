package com.campus.express.service;

import com.campus.express.entity.Courier;

import java.util.List;

public interface CourierService {

    Courier saveCourier(Courier courier);

    Courier updateCourier(Courier courier);

    Courier findById(Long id);

    Courier findByCourierNo(String courierNo);

    Courier findByPhone(String phone);

    List<Courier> findAll();

    List<Courier> searchByKeyword(String keyword);

    boolean deleteCourier(Long id);
}
