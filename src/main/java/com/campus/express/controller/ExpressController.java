package com.campus.express.controller;

import com.alibaba.fastjson.JSONObject;
import com.campus.express.entity.Express;
import com.campus.express.service.ExpressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/express")
public class ExpressController {

    @Autowired
    private ExpressService expressService;

    @GetMapping("/list")
    public Map<String, Object> listExpress() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Express> list = expressService.findAll();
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
    public Map<String, Object> findExpressById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Express express = expressService.findById(id);
            if (express != null) {
                result.put("code", 200);
                result.put("message", "success");
                result.put("data", express);
            } else {
                result.put("code", 404);
                result.put("message", "快递不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/findByNo/{expressNo}")
    public Map<String, Object> findByExpressNo(@PathVariable String expressNo) {
        Map<String, Object> result = new HashMap<>();
        try {
            Express express = expressService.findByExpressNo(expressNo);
            if (express != null) {
                result.put("code", 200);
                result.put("message", "success");
                result.put("data", express);
            } else {
                result.put("code", 404);
                result.put("message", "快递不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/search")
    public Map<String, Object> searchExpress(@RequestParam(required = false) String keyword) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Express> list = expressService.searchByKeyword(keyword);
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
    public Map<String, Object> saveExpress(@RequestBody Express express) {
        Map<String, Object> result = new HashMap<>();
        try {
            Express savedExpress = expressService.saveExpress(express);
            result.put("code", 200);
            result.put("message", "保存成功");
            result.put("data", savedExpress);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @PostMapping("/inbound")
    public Map<String, Object> inboundExpress(@RequestBody Express express) {
        Map<String, Object> result = new HashMap<>();
        try {
            Express savedExpress = expressService.inboundExpress(express);
            result.put("code", 200);
            result.put("message", "入库成功");
            result.put("data", savedExpress);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @PostMapping("/outbound")
    public Map<String, Object> outboundExpress(@RequestBody JSONObject params) {
        Map<String, Object> result = new HashMap<>();
        try {
            String expressNo = params.getString("expressNo");
            String pickupCode = params.getString("pickupCode");
            Express express = expressService.outboundExpress(expressNo, pickupCode);
            if (express != null) {
                result.put("code", 200);
                result.put("message", "取件成功");
                result.put("data", express);
            } else {
                result.put("code", 400);
                result.put("message", "取件验证失败，请检查快递单号和取件码");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @PostMapping("/verify")
    public Map<String, Object> verifyPickup(@RequestBody JSONObject params) {
        Map<String, Object> result = new HashMap<>();
        try {
            String expressNo = params.getString("expressNo");
            String pickupCode = params.getString("pickupCode");
            Express express = expressService.verifyPickup(expressNo, pickupCode);
            if (express != null) {
                result.put("code", 200);
                result.put("message", "验证成功");
                result.put("data", express);
            } else {
                result.put("code", 400);
                result.put("message", "验证失败，请检查快递单号和取件码");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @PutMapping("/update")
    public Map<String, Object> updateExpress(@RequestBody Express express) {
        Map<String, Object> result = new HashMap<>();
        try {
            Express updatedExpress = expressService.updateExpress(express);
            if (updatedExpress != null) {
                result.put("code", 200);
                result.put("message", "更新成功");
                result.put("data", updatedExpress);
            } else {
                result.put("code", 404);
                result.put("message", "快递不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteExpress(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = expressService.deleteExpress(id);
            if (success) {
                result.put("code", 200);
                result.put("message", "删除成功");
            } else {
                result.put("code", 404);
                result.put("message", "快递不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/overdue")
    public Map<String, Object> getOverdueExpress(@RequestParam(defaultValue = "48") int hours) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Express> list = expressService.getOverdueExpress(hours);
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", list);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {
        Map<String, Object> result = new HashMap<>();
        try {
            Map<String, Object> stats = expressService.getStatistics();
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", stats);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/pending")
    public Map<String, Object> getPendingExpress() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Express> list = expressService.findByStatus("待取件");
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", list);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }

    @GetMapping("/picked")
    public Map<String, Object> getPickedExpress() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Express> list = expressService.findByStatus("已取件");
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", list);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", e.getMessage());
        }
        return result;
    }
}
