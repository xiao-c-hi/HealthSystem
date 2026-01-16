package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.FoodRecords;
import com.example.entity.NutritionSummary;
import com.example.mapper.FoodRecordsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务层方法
 */
@Service
public class FoodRecordsService {

    @Resource
    private FoodRecordsMapper foodRecordsMapper;

    public void add(FoodRecords foodRecords) {
        foodRecords.setDate(DateUtil.today());
        foodRecordsMapper.insert(foodRecords);
    }

    public void updateById(FoodRecords foodRecords) {
        foodRecordsMapper.updateById(foodRecords);
    }

    public void deleteById(Integer id) {
        foodRecordsMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            foodRecordsMapper.deleteById(id);
        }
    }

    public FoodRecords selectById(Integer id) {
        return foodRecordsMapper.selectById(id);
    }

    public List<FoodRecords> selectAll(FoodRecords foodRecords) {
        return foodRecordsMapper.selectAll(foodRecords);
    }

    public PageInfo<FoodRecords> selectPage(FoodRecords foodRecords, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<FoodRecords> list = foodRecordsMapper.selectAll(foodRecords);
        return PageInfo.of(list);
    }

    public NutritionSummary getDailyNutritionSummary(Integer userId, String date) {
        NutritionSummary summary = foodRecordsMapper.getDailyNutritionSummary(userId, date);

        // 如果没有数据，返回空对象避免空指针
        if (summary == null) {
            summary = new NutritionSummary();
            summary.setDate(date);
        }

        return summary;
    }
}
