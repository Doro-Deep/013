package com.campus.express.controller;

import com.campus.express.common.PageResult;
import com.campus.express.common.Result;
import com.campus.express.dto.CourierDTO;
import com.campus.express.entity.Courier;
import com.campus.express.service.CourierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courier")
public class CourierController {

    @Autowired
    private CourierService courierService;

    @GetMapping("/list")
    public Result<List<Courier>> listCourier() {
        List<Courier> list = courierService.findAll();
        return Result.success(list);
    }

    @GetMapping("/page")
    public Result<PageResult<Courier>> listCourierWithPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<Courier> page = courierService.findAllWithPage(pageNum, pageSize);
        return Result.success(page);
    }

    @GetMapping("/find/{id}")
    public Result<Courier> findCourierById(@PathVariable Long id) {
        Courier courier = courierService.findById(id);
        if (courier != null) {
            return Result.success(courier);
        }
        return Result.notFound("快递员不存在");
    }

    @GetMapping("/search")
    public Result<List<Courier>> searchCourier(@RequestParam(required = false) String keyword) {
        List<Courier> list = courierService.searchByKeyword(keyword);
        return Result.success(list);
    }

    @GetMapping("/search/page")
    public Result<PageResult<Courier>> searchCourierWithPage(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<Courier> page = courierService.searchByKeywordWithPage(keyword, pageNum, pageSize);
        return Result.success(page);
    }

    @PostMapping("/save")
    public Result<Courier> saveCourier(@Validated @RequestBody CourierDTO dto) {
        Courier savedCourier = courierService.saveCourier(dto);
        return Result.success("保存成功", savedCourier);
    }

    @PutMapping("/update")
    public Result<Courier> updateCourier(@Validated @RequestBody CourierDTO dto) {
        if (dto.getId() == null) {
            return Result.badRequest("ID不能为空");
        }
        Courier updatedCourier = courierService.updateCourier(dto);
        return Result.success("更新成功", updatedCourier);
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteCourier(@PathVariable Long id) {
        boolean success = courierService.deleteCourier(id);
        if (success) {
            return Result.success();
        }
        return Result.notFound("快递员不存在");
    }
}
