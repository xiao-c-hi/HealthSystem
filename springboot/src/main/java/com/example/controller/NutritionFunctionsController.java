package com.example.controller;

import com.example.common.Result;
import com.example.entity.EatingRecords;
import com.example.entity.NutritionFunctions;
import com.example.service.NutritionFunctionsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 前端请求接口
 */
@RestController
@RequestMapping("/nutritionFunctions")
public class NutritionFunctionsController {

    @Resource
    private NutritionFunctionsService nutritionFunctionsService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody NutritionFunctions nutritionFunctions) {
        nutritionFunctionsService.add(nutritionFunctions);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody NutritionFunctions nutritionFunctions) {
        nutritionFunctionsService.updateById(nutritionFunctions);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        nutritionFunctionsService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        nutritionFunctionsService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        NutritionFunctions nutritionFunctions = nutritionFunctionsService.selectById(id);
        return Result.success(nutritionFunctions);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(NutritionFunctions nutritionFunctions) {
        List<NutritionFunctions> list = nutritionFunctionsService.selectAll(nutritionFunctions);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(NutritionFunctions nutritionFunctions,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<NutritionFunctions> pageInfo = nutritionFunctionsService.selectPage(nutritionFunctions, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    /**
     * 根据营养素名称查询记录
     */
    @GetMapping("/selectByNutrientName")
    public Result selectByNutrientName(@RequestParam String nutrientName) {
        List<NutritionFunctions> list = nutritionFunctionsService.selectByNutrientName(nutrientName);
        return Result.success(list);
    }

    /**
     * 根据作用描述查询记录
     */
    @GetMapping("/selectByFunctionDescription")
    public Result selectByFunctionDescription(@RequestParam String functionDescription) {
        List<NutritionFunctions> list = nutritionFunctionsService.selectByFunctionDescription(functionDescription);
        return Result.success(list);
    }

}
