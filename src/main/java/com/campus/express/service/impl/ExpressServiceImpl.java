package com.campus.express.service.impl;

import com.campus.express.entity.Express;
import com.campus.express.repository.ExpressRepository;
import com.campus.express.service.ExpressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

@Service
@Transactional
public class ExpressServiceImpl implements ExpressService {

    @Autowired
    private ExpressRepository expressRepository;

    private String generatePickupCode() {
        Random random = new Random();
        return String.format("%06d", random.nextInt(1000000));
    }

    @Override
    public Express saveExpress(Express express) {
        if (express.getPickupCode() == null || express.getPickupCode().isEmpty()) {
            express.setPickupCode(generatePickupCode());
        }
        if (express.getStatus() == null || express.getStatus().isEmpty()) {
            express.setStatus("待取件");
        }
        return expressRepository.save(express);
    }

    @Override
    public Express updateExpress(Express express) {
        Optional<Express> existingExpress = expressRepository.findById(express.getId());
        if (existingExpress.isPresent()) {
            return expressRepository.save(express);
        }
        return null;
    }

    @Override
    public Express findById(Long id) {
        return expressRepository.findById(id).orElse(null);
    }

    @Override
    public Express findByExpressNo(String expressNo) {
        return expressRepository.findByExpressNo(expressNo).orElse(null);
    }

    @Override
    public List<Express> findAll() {
        return expressRepository.findAll();
    }

    @Override
    public List<Express> findByStatus(String status) {
        return expressRepository.findByStatus(status);
    }

    @Override
    public List<Express> searchByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return expressRepository.findAll();
        }
        return expressRepository.searchByKeyword(keyword);
    }

    @Override
    public boolean deleteExpress(Long id) {
        if (expressRepository.existsById(id)) {
            expressRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public Express inboundExpress(Express express) {
        if (express.getInboundTime() == null) {
            express.setInboundTime(LocalDateTime.now());
        }
        express.setStatus("待取件");
        express.setPickupCode(generatePickupCode());
        return expressRepository.save(express);
    }

    @Override
    public Express outboundExpress(String expressNo, String pickupCode) {
        Optional<Express> expressOpt = expressRepository.findByExpressNo(expressNo);
        if (expressOpt.isPresent()) {
            Express express = expressOpt.get();
            if (express.getStatus().equals("待取件") && express.getPickupCode().equals(pickupCode)) {
                express.setStatus("已取件");
                express.setOutboundTime(LocalDateTime.now());
                return expressRepository.save(express);
            }
        }
        return null;
    }

    @Override
    public Express verifyPickup(String expressNo, String pickupCode) {
        Optional<Express> expressOpt = expressRepository.findByExpressNo(expressNo);
        if (expressOpt.isPresent()) {
            Express express = expressOpt.get();
            if (express.getStatus().equals("待取件") && express.getPickupCode().equals(pickupCode)) {
                return express;
            }
        }
        return null;
    }

    @Override
    public List<Express> getOverdueExpress(int hours) {
        LocalDateTime overdueTime = LocalDateTime.now().minusHours(hours);
        return expressRepository.findOverdueExpress(overdueTime);
    }

    @Override
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalExpress", expressRepository.count());
        stats.put("pendingCount", countPending());
        stats.put("pickedCount", countPicked());
        stats.put("todayInbound", countTodayInbound());
        stats.put("todayOutbound", countTodayOutbound());
        stats.put("overdueCount", getOverdueExpress(48).size());
        return stats;
    }

    @Override
    public long countPending() {
        return expressRepository.countByStatus("待取件");
    }

    @Override
    public long countPicked() {
        return expressRepository.countByStatus("已取件");
    }

    @Override
    public long countTodayInbound() {
        LocalDateTime startTime = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        List<Express> list = expressRepository.findByInboundTimeBetween(startTime, endTime);
        return list.size();
    }

    @Override
    public long countTodayOutbound() {
        LocalDateTime startTime = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
        List<Express> list = expressRepository.findByOutboundTimeBetween(startTime, endTime);
        return list.size();
    }
}
