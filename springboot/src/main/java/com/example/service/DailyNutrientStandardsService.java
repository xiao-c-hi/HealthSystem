package com.example.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.example.entity.DailyNutrientStandards;
import com.example.exception.CustomException;
import com.example.mapper.DailyNutrientStandardsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务层方法
 */
@Service
public class DailyNutrientStandardsService {

    @Resource
    private DailyNutrientStandardsMapper dailyNutrientStandardsMapper;

    public void add(DailyNutrientStandards dailyNutrientStandards) {
        if (StrUtil.isBlank(dailyNutrientStandards.getDate())) {
            dailyNutrientStandards.setDate(DateUtil.today());
        }
        dailyNutrientStandardsMapper.insert(dailyNutrientStandards);
    }

    public void updateById(DailyNutrientStandards dailyNutrientStandards) {
        dailyNutrientStandardsMapper.updateById(dailyNutrientStandards);
    }

    public void deleteById(Integer id) {
        dailyNutrientStandardsMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            dailyNutrientStandardsMapper.deleteById(id);
        }
    }

    public DailyNutrientStandards selectById(Integer id) {
        return dailyNutrientStandardsMapper.selectById(id);
    }

    public List<DailyNutrientStandards> selectAll(DailyNutrientStandards dailyNutrientStandards) {
        return dailyNutrientStandardsMapper.selectAll(dailyNutrientStandards);
    }

    public PageInfo<DailyNutrientStandards> selectPage(DailyNutrientStandards dailyNutrientStandards, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<DailyNutrientStandards> list = dailyNutrientStandardsMapper.selectAll(dailyNutrientStandards);
        return PageInfo.of(list);
    }

    public List<DailyNutrientStandards> selectByCondition(
            String ageRange,
            Integer gender,
            Integer weight,
            Integer height
    ) {
        return dailyNutrientStandardsMapper.selectByCondition(ageRange, gender, weight, height);
    }

    public List<DailyNutrientStandards> selectByCondition2(
            String ageRange,
            Integer gender
    ) {
        return dailyNutrientStandardsMapper.selectByCondition2(ageRange, gender);
    }
}