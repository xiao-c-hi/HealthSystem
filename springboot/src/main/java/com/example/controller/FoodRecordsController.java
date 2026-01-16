package com.example.controller;

import com.example.common.Result;
import com.example.entity.FoodRecords;
import com.example.entity.NutritionSummary;
import com.example.service.FoodRecordsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * 前端请求接口
 */
@RestController
@RequestMapping("/foodRecords")
public class FoodRecordsController {

    @Resource
    private FoodRecordsService foodRecordsService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody FoodRecords foodRecords) {
        foodRecordsService.add(foodRecords);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody FoodRecords foodRecords) {
        foodRecordsService.updateById(foodRecords);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        foodRecordsService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        foodRecordsService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        FoodRecords foodRecords = foodRecordsService.selectById(id);
        return Result.success(foodRecords);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(FoodRecords foodRecords) {
        List<FoodRecords> list = foodRecordsService.selectAll(foodRecords);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(FoodRecords foodRecords,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<FoodRecords> pageInfo = foodRecordsService.selectPage(foodRecords, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    /**
     * 获取每日营养汇总
     *
     * @param userId 用户ID
     * @param date 查询日期 (格式: yyyy-MM-dd)
     * @return 营养汇总数据
     */
    @GetMapping("/daily-nutrition")
    public Result getDailyNutritionSummary(
            @RequestParam("userId") Integer userId,
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        // 将LocalDate转换为字符串格式（yyyy-MM-dd）
        String dateStr = date.toString();
        NutritionSummary summary = foodRecordsService.getDailyNutritionSummary(userId, dateStr);

        return Result.success(summary);
    }
}
