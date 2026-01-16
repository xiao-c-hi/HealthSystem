package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.NutritionRecords;
import com.example.mapper.NutritionRecordsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务层方法
 */
@Service
public class NutritionRecordsService {

    @Resource
    private NutritionRecordsMapper nutritionRecordsMapper;

    public void add(NutritionRecords nutritionRecords) {
        nutritionRecords.setDate(DateUtil.today());
        nutritionRecordsMapper.insert(nutritionRecords);
    }

    public void updateById(NutritionRecords nutritionRecords) {
        nutritionRecordsMapper.updateById(nutritionRecords);
    }

    public void deleteById(Integer id) {
        nutritionRecordsMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            nutritionRecordsMapper.deleteById(id);
        }
    }

    public NutritionRecords selectById(Integer id) {
        return nutritionRecordsMapper.selectById(id);
    }

    public List<NutritionRecords> selectAll(NutritionRecords nutritionRecords) {
        return nutritionRecordsMapper.selectAll(nutritionRecords);
    }

    public PageInfo<NutritionRecords> selectPage(NutritionRecords nutritionRecords, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<NutritionRecords> list = nutritionRecordsMapper.selectAll(nutritionRecords);
        return PageInfo.of(list);
    }

    /**
     * 根据营养素名称查询记录
     */
    public List<NutritionRecords> selectByNutrientName(String nutrientName) {
        return nutritionRecordsMapper.selectByNutrientName(nutrientName);
    }

    /**
     * 根据功能目标查询记录
     */
    public List<NutritionRecords> selectByFunctionGoal(String functionGoal) {
        return nutritionRecordsMapper.selectByFunctionGoal(functionGoal);
    }

}
