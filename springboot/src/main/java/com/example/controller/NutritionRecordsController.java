package com.example.controller;

import com.example.common.Result;
import com.example.entity.NutritionRecords;
import com.example.service.NutritionRecordsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 前端请求接口
 */
@RestController
@RequestMapping("/nutritionRecords")
public class NutritionRecordsController {

    @Resource
    private NutritionRecordsService nutritionRecordsService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody NutritionRecords nutritionRecords) {
        nutritionRecordsService.add(nutritionRecords);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody NutritionRecords nutritionRecords) {
        nutritionRecordsService.updateById(nutritionRecords);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        nutritionRecordsService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        nutritionRecordsService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        NutritionRecords nutritionRecords = nutritionRecordsService.selectById(id);
        return Result.success(nutritionRecords);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(NutritionRecords nutritionRecords) {
        List<NutritionRecords> list = nutritionRecordsService.selectAll(nutritionRecords);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(NutritionRecords nutritionRecords,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<NutritionRecords> pageInfo = nutritionRecordsService.selectPage(nutritionRecords, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    /**
     * 根据营养素名称查询记录
     */
    @GetMapping("/selectByNutrientName")
    public Result selectByNutrientName(@RequestParam String nutrientName) {
        List<NutritionRecords> list = nutritionRecordsService.selectByNutrientName(nutrientName);
        return Result.success(list);
    }

    /**
     * 根据功能目标查询记录
     */
    @GetMapping("/selectByFunctionGoal")
    public Result selectByFunctionGoal(@RequestParam String functionGoal) {
        List<NutritionRecords> list = nutritionRecordsService.selectByFunctionGoal(functionGoal);
        return Result.success(list);
    }

}
