package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.EatingRecords;
import com.example.entity.NutritionFunctions;
import com.example.mapper.NutritionFunctionsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 业务层方法
 */
@Service
public class NutritionFunctionsService {

    @Resource
    private NutritionFunctionsMapper nutritionFunctionsMapper;

    @Resource
    private EatingRecordsService eatingRecordsService;

    public void add(NutritionFunctions nutritionFunctions) {
        nutritionFunctions.setDate(DateUtil.today());
        nutritionFunctionsMapper.insert(nutritionFunctions);
    }

    public void updateById(NutritionFunctions nutritionFunctions) {
        nutritionFunctionsMapper.updateById(nutritionFunctions);
    }

    public void deleteById(Integer id) {
        nutritionFunctionsMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            nutritionFunctionsMapper.deleteById(id);
        }
    }

    public NutritionFunctions selectById(Integer id) {
        return nutritionFunctionsMapper.selectById(id);
    }

    public List<NutritionFunctions> selectAll(NutritionFunctions nutritionFunctions) {
        return nutritionFunctionsMapper.selectAll(nutritionFunctions);
    }

    public PageInfo<NutritionFunctions> selectPage(NutritionFunctions nutritionFunctions, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<NutritionFunctions> list = nutritionFunctionsMapper.selectAll(nutritionFunctions);
        return PageInfo.of(list);
    }

    /**
     * 根据营养素名称查询记录
     */
    public List<NutritionFunctions> selectByNutrientName(String nutrientName) {
        return nutritionFunctionsMapper.selectByNutrientName(nutrientName);
    }

    /**
     * 根据作用描述查询记录
     */
    public List<NutritionFunctions> selectByFunctionDescription(String functionDescription) {
        return nutritionFunctionsMapper.selectByFunctionDescription(functionDescription);
    }

    /**
     * 根据作用描述查询食物
     */
    public List<EatingRecords> getFoodsByFunction(String functionDescription) {
        // 1. 先根据作用描述查询关联的营养素
        List<NutritionFunctions> nutrients = this.selectByFunctionDescription(functionDescription);

        // 2. 提取所有营养素名称
        List<String> nutrientNames = nutrients.stream()
                .map(NutritionFunctions::getNutrientName)
                .collect(Collectors.toList());

        // 3. 根据营养素名称查询关联的食物（调用已有接口）
        List<EatingRecords> foods = new ArrayList<>();
        for (String nutrientName : nutrientNames) {
            foods.addAll(eatingRecordsService.selectFoodsByNutrient(nutrientName));
        }

        // 4. 去重（避免同一种食物被多次返回）
        return foods.stream()
                .distinct()
                .collect(Collectors.toList());
    }

}