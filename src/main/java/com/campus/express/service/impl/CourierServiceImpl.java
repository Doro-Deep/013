package com.campus.express.service.impl;

import com.campus.express.entity.Courier;
import com.campus.express.repository.CourierRepository;
import com.campus.express.service.CourierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CourierServiceImpl implements CourierService {

    @Autowired
    private CourierRepository courierRepository;

    @Override
    public Courier saveCourier(Courier courier) {
        if (courier.getStatus() == null || courier.getStatus().isEmpty()) {
            courier.setStatus("正常");
        }
        return courierRepository.save(courier);
    }

    @Override
    public Courier updateCourier(Courier courier) {
        Optional<Courier> existingCourier = courierRepository.findById(courier.getId());
        if (existingCourier.isPresent()) {
            return courierRepository.save(courier);
        }
        return null;
    }

    @Override
    public Courier findById(Long id) {
        return courierRepository.findById(id).orElse(null);
    }

    @Override
    public Courier findByCourierNo(String courierNo) {
        return courierRepository.findByCourierNo(courierNo).orElse(null);
    }

    @Override
    public Courier findByPhone(String phone) {
        return courierRepository.findByPhone(phone).orElse(null);
    }

    @Override
    public List<Courier> findAll() {
        return courierRepository.findAll();
    }

    @Override
    public List<Courier> searchByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return courierRepository.findAll();
        }
        return courierRepository.searchByKeyword(keyword);
    }

    @Override
    public boolean deleteCourier(Long id) {
        if (courierRepository.existsById(id)) {
            courierRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
