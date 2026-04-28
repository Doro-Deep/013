package com.campus.express.service.impl;

import com.campus.express.common.PageResult;
import com.campus.express.dto.ExpressInboundDTO;
import com.campus.express.dto.ExpressUpdateDTO;
import com.campus.express.dto.PickupDTO;
import com.campus.express.entity.Express;
import com.campus.express.exception.BusinessException;
import com.campus.express.repository.ExpressRepository;
import com.campus.express.service.ExpressService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
    public PageResult<Express> findAllWithPage(int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1 || pageSize > 100) {
            pageSize = 10;
        }
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "inboundTime"));
        Page<Express> page = expressRepository.findAll(pageable);
        return PageResult.of(page);
    }

    @Override
    public List<Express> findByStatus(String status) {
        return expressRepository.findByStatus(status);
    }

    @Override
    public PageResult<Express> findByStatusWithPage(String status, int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1 || pageSize > 100) {
            pageSize = 10;
        }
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "inboundTime"));
        Page<Express> page = expressRepository.findByStatus(status, pageable);
        return PageResult.of(page);
    }

    @Override
    public List<Express> searchByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return expressRepository.findAll();
        }
        return expressRepository.searchByKeyword(keyword);
    }

    @Override
    public PageResult<Express> searchByKeywordWithPage(String keyword, int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1 || pageSize > 100) {
            pageSize = 10;
        }
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "inboundTime"));
        Page<Express> page;
        if (keyword == null || keyword.trim().isEmpty()) {
            page = expressRepository.findAll(pageable);
        } else {
            page = expressRepository.searchByKeyword(keyword, pageable);
        }
        return PageResult.of(page);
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
        if (express.getExpressNo() == null || express.getExpressNo().trim().isEmpty()) {
            throw BusinessException.paramError("快递单号不能为空");
        }
        if (expressRepository.existsByExpressNo(express.getExpressNo())) {
            throw BusinessException.of("该快递单号已存在");
        }
        if (express.getInboundTime() == null) {
            express.setInboundTime(LocalDateTime.now());
        }
        express.setStatus("待取件");
        express.setPickupCode(generatePickupCode());
        return expressRepository.save(express);
    }

    @Override
    public Express inboundExpress(ExpressInboundDTO dto) {
        if (expressRepository.existsByExpressNo(dto.getExpressNo())) {
            throw BusinessException.of("该快递单号已存在");
        }
        Express express = new Express();
        BeanUtils.copyProperties(dto, express);
        express.setStatus("待取件");
        express.setPickupCode(generatePickupCode());
        express.setInboundTime(LocalDateTime.now());
        return expressRepository.save(express);
    }

    @Override
    public Express outboundExpress(String expressNo, String pickupCode) {
        Optional<Express> expressOpt = expressRepository.findByExpressNo(expressNo);
        if (!expressOpt.isPresent()) {
            throw BusinessException.notFound("快递不存在");
        }
        Express express = expressOpt.get();
        if (!express.getStatus().equals("待取件")) {
            throw BusinessException.of("该快递状态不是待取件");
        }
        if (!express.getPickupCode().equals(pickupCode)) {
            throw BusinessException.paramError("取件码错误");
        }
        express.setStatus("已取件");
        express.setOutboundTime(LocalDateTime.now());
        return expressRepository.save(express);
    }

    @Override
    public Express outboundExpress(PickupDTO dto) {
        return outboundExpress(dto.getExpressNo(), dto.getPickupCode());
    }

    @Override
    public Express verifyPickup(String expressNo, String pickupCode) {
        Optional<Express> expressOpt = expressRepository.findByExpressNo(expressNo);
        if (!expressOpt.isPresent()) {
            throw BusinessException.notFound("快递不存在");
        }
        Express express = expressOpt.get();
        if (!express.getStatus().equals("待取件")) {
            throw BusinessException.of("该快递已被取走");
        }
        if (!express.getPickupCode().equals(pickupCode)) {
            throw BusinessException.paramError("取件码错误");
        }
        return express;
    }

    @Override
    public Express verifyPickup(PickupDTO dto) {
        return verifyPickup(dto.getExpressNo(), dto.getPickupCode());
    }

    @Override
    public Express updateExpress(ExpressUpdateDTO dto) {
        Optional<Express> expressOpt = expressRepository.findById(dto.getId());
        if (!expressOpt.isPresent()) {
            throw BusinessException.notFound("快递不存在");
        }
        Express express = expressOpt.get();
        if (dto.getExpressCompany() != null) {
            express.setExpressCompany(dto.getExpressCompany());
        }
        if (dto.getSenderName() != null) {
            express.setSenderName(dto.getSenderName());
        }
        if (dto.getSenderPhone() != null) {
            express.setSenderPhone(dto.getSenderPhone());
        }
        if (dto.getReceiverName() != null) {
            express.setReceiverName(dto.getReceiverName());
        }
        if (dto.getReceiverPhone() != null) {
            express.setReceiverPhone(dto.getReceiverPhone());
        }
        if (dto.getReceiverAddress() != null) {
            express.setReceiverAddress(dto.getReceiverAddress());
        }
        if (dto.getPackageType() != null) {
            express.setPackageType(dto.getPackageType());
        }
        if (dto.getWeight() != null) {
            express.setWeight(dto.getWeight());
        }
        if (dto.getCabinetNo() != null) {
            express.setCabinetNo(dto.getCabinetNo());
        }
        if (dto.getStatus() != null) {
            express.setStatus(dto.getStatus());
        }
        if (dto.getRemarks() != null) {
            express.setRemarks(dto.getRemarks());
        }
        return expressRepository.save(express);
    }

    @Override
    public List<Express> getOverdueExpress(int hours) {
        LocalDateTime overdueTime = LocalDateTime.now().minusHours(hours);
        return expressRepository.findOverdueExpress(overdueTime);
    }

    @Override
    public PageResult<Express> getOverdueExpressWithPage(int hours, int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1 || pageSize > 100) {
            pageSize = 10;
        }
        LocalDateTime overdueTime = LocalDateTime.now().minusHours(hours);
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "inboundTime"));
        Page<Express> page = expressRepository.findOverdueExpress(overdueTime, pageable);
        return PageResult.of(page);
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
