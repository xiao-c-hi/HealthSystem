package com.example.controller;

import com.example.common.Result;
import com.example.entity.DailyNutrientStandards;
import com.example.service.DailyNutrientStandardsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 前端请求接口
 */
@RestController
@RequestMapping("/dailyNutrientStandards")
public class DailyNutrientStandardsController {

    @Resource
    private DailyNutrientStandardsService dailyNutrientStandardsService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody DailyNutrientStandards dailyNutrientStandards) {
        dailyNutrientStandardsService.add(dailyNutrientStandards);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody DailyNutrientStandards dailyNutrientStandards) {
        dailyNutrientStandardsService.updateById(dailyNutrientStandards);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        dailyNutrientStandardsService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        dailyNutrientStandardsService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        DailyNutrientStandards dailyNutrientStandards = dailyNutrientStandardsService.selectById(id);
        return Result.success(dailyNutrientStandards);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(DailyNutrientStandards dailyNutrientStandards) {
        List<DailyNutrientStandards> list = dailyNutrientStandardsService.selectAll(dailyNutrientStandards);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(DailyNutrientStandards dailyNutrientStandards,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<DailyNutrientStandards> pageInfo = dailyNutrientStandardsService.selectPage(dailyNutrientStandards, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @GetMapping("/queryByCondition")
    public Result queryByCondition(
            @RequestParam(required = false) String ageRange,
            @RequestParam(required = false) Integer gender,
            @RequestParam(required = false) Integer weight,
            @RequestParam(required = false) Integer height
    ) {
        List<DailyNutrientStandards> list = dailyNutrientStandardsService.selectByCondition(ageRange, gender, weight, height);
        return Result.success(list);
    }

    @GetMapping("/queryByCondition2")
    public Result queryByCondition2(
            @RequestParam(required = false) String ageRange,
            @RequestParam(required = false) Integer gender
    ) {
        List<DailyNutrientStandards> list = dailyNutrientStandardsService.selectByCondition2(ageRange, gender);
        return Result.success(list);
    }
}
