package com.campus.express.controller;

import com.campus.express.entity.Courier;
import com.campus.express.service.CourierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/courier")
public class CourierController {

    @Autowired
    private CourierService courierService;

    @GetMapping("/list")
    public Map<String, Object> listCourier() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Courier> list = courierService.findAll();
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", list);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/find/{id}")
    public Map<String, Object> findCourierById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Courier courier = courierService.findById(id);
            if (courier != null) {
                result.put("code", 200);
                result.put("message", "success");
                result.put("data", courier);
            } else {
                result.put("code", 404);
                result.put("message", "快递员不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/search")
    public Map<String, Object> searchCourier(@RequestParam(required = false) String keyword) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Courier> list = courierService.searchByKeyword(keyword);
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", list);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @PostMapping("/save")
    public Map<String, Object> saveCourier(@RequestBody Courier courier) {
        Map<String, Object> result = new HashMap<>();
        try {
            Courier savedCourier = courierService.saveCourier(courier);
            result.put("code", 200);
            result.put("message", "保存成功");
            result.put("data", savedCourier);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @PutMapping("/update")
    public Map<String, Object> updateCourier(@RequestBody Courier courier) {
        Map<String, Object> result = new HashMap<>();
        try {
            Courier updatedCourier = courierService.updateCourier(courier);
            if (updatedCourier != null) {
                result.put("code", 200);
                result.put("message", "更新成功");
                result.put("data", updatedCourier);
            } else {
                result.put("code", 404);
                result.put("message", "快递员不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteCourier(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = courierService.deleteCourier(id);
            if (success) {
                result.put("code", 200);
                result.put("message", "删除成功");
            } else {
                result.put("code", 404);
                result.put("message", "快递员不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }
}
