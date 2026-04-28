package com.campus.express.service.impl;

import com.campus.express.common.PageResult;
import com.campus.express.dto.CourierDTO;
import com.campus.express.entity.Courier;
import com.campus.express.exception.BusinessException;
import com.campus.express.repository.CourierRepository;
import com.campus.express.service.CourierService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
        if (courier.getCourierNo() == null || courier.getCourierNo().trim().isEmpty()) {
            throw BusinessException.paramError("快递员编号不能为空");
        }
        if (courierRepository.existsByCourierNo(courier.getCourierNo())) {
            throw BusinessException.of("快递员编号已存在");
        }
        if (courier.getStatus() == null || courier.getStatus().isEmpty()) {
            courier.setStatus("正常");
        }
        return courierRepository.save(courier);
    }

    @Override
    public Courier saveCourier(CourierDTO dto) {
        if (courierRepository.existsByCourierNo(dto.getCourierNo())) {
            throw BusinessException.of("快递员编号已存在");
        }
        Courier courier = new Courier();
        BeanUtils.copyProperties(dto, courier);
        if (courier.getStatus() == null || courier.getStatus().isEmpty()) {
            courier.setStatus("正常");
        }
        return courierRepository.save(courier);
    }

    @Override
    public Courier updateCourier(Courier courier) {
        Optional<Courier> existingCourier = courierRepository.findById(courier.getId());
        if (!existingCourier.isPresent()) {
            throw BusinessException.notFound("快递员不存在");
        }
        return courierRepository.save(courier);
    }

    @Override
    public Courier updateCourier(CourierDTO dto) {
        Optional<Courier> existingOpt = courierRepository.findById(dto.getId());
        if (!existingOpt.isPresent()) {
            throw BusinessException.notFound("快递员不存在");
        }
        Courier courier = existingOpt.get();
        if (dto.getCourierNo() != null && !dto.getCourierNo().equals(courier.getCourierNo())) {
            if (courierRepository.existsByCourierNo(dto.getCourierNo())) {
                throw BusinessException.of("快递员编号已存在");
            }
            courier.setCourierNo(dto.getCourierNo());
        }
        if (dto.getName() != null) {
            courier.setName(dto.getName());
        }
        if (dto.getPhone() != null) {
            courier.setPhone(dto.getPhone());
        }
        if (dto.getIdCard() != null) {
            courier.setIdCard(dto.getIdCard());
        }
        if (dto.getExpressCompany() != null) {
            courier.setExpressCompany(dto.getExpressCompany());
        }
        if (dto.getWorkArea() != null) {
            courier.setWorkArea(dto.getWorkArea());
        }
        if (dto.getStatus() != null) {
            courier.setStatus(dto.getStatus());
        }
        return courierRepository.save(courier);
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
    public PageResult<Courier> findAllWithPage(int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1 || pageSize > 100) {
            pageSize = 10;
        }
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Page<Courier> page = courierRepository.findAll(pageable);
        return PageResult.of(page);
    }

    @Override
    public List<Courier> searchByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return courierRepository.findAll();
        }
        return courierRepository.searchByKeyword(keyword);
    }

    @Override
    public PageResult<Courier> searchByKeywordWithPage(String keyword, int pageNum, int pageSize) {
        if (pageNum < 1) {
            pageNum = 1;
        }
        if (pageSize < 1 || pageSize > 100) {
            pageSize = 10;
        }
        Pageable pageable = PageRequest.of(pageNum - 1, pageSize, Sort.by(Sort.Direction.DESC, "createTime"));
        Page<Courier> page;
        if (keyword == null || keyword.trim().isEmpty()) {
            page = courierRepository.findAll(pageable);
        } else {
            page = courierRepository.searchByKeyword(keyword, pageable);
        }
        return PageResult.of(page);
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
