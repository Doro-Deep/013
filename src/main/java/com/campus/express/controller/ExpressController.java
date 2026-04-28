package com.campus.express.controller;

import com.campus.express.common.PageResult;
import com.campus.express.common.Result;
import com.campus.express.dto.ExpressInboundDTO;
import com.campus.express.dto.ExpressUpdateDTO;
import com.campus.express.dto.PickupDTO;
import com.campus.express.entity.Express;
import com.campus.express.service.ExpressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/express")
public class ExpressController {

    @Autowired
    private ExpressService expressService;

    @GetMapping("/list")
    public Result<List<Express>> listExpress() {
        List<Express> list = expressService.findAll();
        return Result.success(list);
    }

    @GetMapping("/page")
    public Result<PageResult<Express>> listExpressWithPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<Express> page = expressService.findAllWithPage(pageNum, pageSize);
        return Result.success(page);
    }

    @GetMapping("/find/{id}")
    public Result<Express> findExpressById(@PathVariable Long id) {
        Express express = expressService.findById(id);
        if (express != null) {
            return Result.success(express);
        }
        return Result.notFound("快递不存在");
    }

    @GetMapping("/findByNo/{expressNo}")
    public Result<Express> findByExpressNo(@PathVariable String expressNo) {
        Express express = expressService.findByExpressNo(expressNo);
        if (express != null) {
            return Result.success(express);
        }
        return Result.notFound("快递不存在");
    }

    @GetMapping("/search")
    public Result<List<Express>> searchExpress(@RequestParam(required = false) String keyword) {
        List<Express> list = expressService.searchByKeyword(keyword);
        return Result.success(list);
    }

    @GetMapping("/search/page")
    public Result<PageResult<Express>> searchExpressWithPage(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<Express> page = expressService.searchByKeywordWithPage(keyword, pageNum, pageSize);
        return Result.success(page);
    }

    @PostMapping("/save")
    public Result<Express> saveExpress(@Validated @RequestBody Express express) {
        Express savedExpress = expressService.saveExpress(express);
        return Result.success("保存成功", savedExpress);
    }

    @PostMapping("/inbound")
    public Result<Express> inboundExpress(@Validated @RequestBody ExpressInboundDTO dto) {
        Express savedExpress = expressService.inboundExpress(dto);
        return Result.success("入库成功", savedExpress);
    }

    @PostMapping("/outbound")
    public Result<Express> outboundExpress(@Validated @RequestBody PickupDTO dto) {
        Express express = expressService.outboundExpress(dto);
        return Result.success("取件成功", express);
    }

    @PostMapping("/verify")
    public Result<Express> verifyPickup(@Validated @RequestBody PickupDTO dto) {
        Express express = expressService.verifyPickup(dto);
        return Result.success("验证成功", express);
    }

    @PutMapping("/update")
    public Result<Express> updateExpress(@Validated @RequestBody ExpressUpdateDTO dto) {
        Express updatedExpress = expressService.updateExpress(dto);
        return Result.success("更新成功", updatedExpress);
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteExpress(@PathVariable Long id) {
        boolean success = expressService.deleteExpress(id);
        if (success) {
            return Result.success();
        }
        return Result.notFound("快递不存在");
    }

    @GetMapping("/overdue")
    public Result<List<Express>> getOverdueExpress(@RequestParam(defaultValue = "48") int hours) {
        List<Express> list = expressService.getOverdueExpress(hours);
        return Result.success(list);
    }

    @GetMapping("/overdue/page")
    public Result<PageResult<Express>> getOverdueExpressWithPage(
            @RequestParam(defaultValue = "48") int hours,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<Express> page = expressService.getOverdueExpressWithPage(hours, pageNum, pageSize);
        return Result.success(page);
    }

    @GetMapping("/statistics")
    public Result<Map<String, Object>> getStatistics() {
        Map<String, Object> stats = expressService.getStatistics();
        return Result.success(stats);
    }

    @GetMapping("/pending")
    public Result<List<Express>> getPendingExpress() {
        List<Express> list = expressService.findByStatus("待取件");
        return Result.success(list);
    }

    @GetMapping("/pending/page")
    public Result<PageResult<Express>> getPendingExpressWithPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<Express> page = expressService.findByStatusWithPage("待取件", pageNum, pageSize);
        return Result.success(page);
    }

    @GetMapping("/picked")
    public Result<List<Express>> getPickedExpress() {
        List<Express> list = expressService.findByStatus("已取件");
        return Result.success(list);
    }

    @GetMapping("/picked/page")
    public Result<PageResult<Express>> getPickedExpressWithPage(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<Express> page = expressService.findByStatusWithPage("已取件", pageNum, pageSize);
        return Result.success(page);
    }
}
