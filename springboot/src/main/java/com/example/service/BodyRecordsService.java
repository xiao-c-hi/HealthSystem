package com.example.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.example.entity.BodyRecords;
import com.example.exception.CustomException;
import com.example.mapper.BodyRecordsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务层方法
 */
@Service
public class BodyRecordsService {

    @Resource
    private BodyRecordsMapper bodyRecordsMapper;

    public void add(BodyRecords bodyRecords) {
        if (StrUtil.isBlank(bodyRecords.getRecordDate())) {
            bodyRecords.setRecordDate(DateUtil.today());
        }
        BodyRecords dbRecords = bodyRecordsMapper.selectByUserIdAndDate(bodyRecords.getUserId(), bodyRecords.getRecordDate());
        if (dbRecords != null) {
            throw new CustomException("500", "您今天已经记录过身体指标数据");
        }
        // 在插入之前计算并设置体脂率、BMI 和身体分数
        bodyRecords.setDerivedData(bodyRecords.calculateDerivedData());
        bodyRecords.setBMI(bodyRecords.calculateBMI());
        bodyRecords.setBodyScore(bodyRecords.calculateBodyScore());
        bodyRecordsMapper.insert(bodyRecords);
    }

    public void updateById(BodyRecords bodyRecords) {
        // 计算并设置体脂率、BMI 和身体分数
        bodyRecords.setDerivedData(bodyRecords.calculateDerivedData());
        bodyRecords.setBMI(bodyRecords.calculateBMI());
        bodyRecords.setBodyScore(bodyRecords.calculateBodyScore());

        bodyRecordsMapper.updateById(bodyRecords);
    }

    public void deleteById(Integer id) {
        bodyRecordsMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            bodyRecordsMapper.deleteById(id);
        }
    }

    public BodyRecords selectById(Integer id) {
        return bodyRecordsMapper.selectById(id);
    }

    public List<BodyRecords> selectAll(BodyRecords bodyRecords) {
        return bodyRecordsMapper.selectAll(bodyRecords);
    }

    public PageInfo<BodyRecords> selectPage(BodyRecords bodyRecords, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<BodyRecords> list = bodyRecordsMapper.selectAll(bodyRecords);
        return PageInfo.of(list);
    }

}