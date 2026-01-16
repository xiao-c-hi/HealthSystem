package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.MedicalReports;
import com.example.mapper.MedicalReportsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务层方法
 */
@Service
public class MedicalReportsService {

    @Resource
    private MedicalReportsMapper medicalReportsMapper;

    public void add(MedicalReports medicalReports) {
        medicalReports.setDate(DateUtil.today());
        medicalReportsMapper.insert(medicalReports);
    }

    public void updateById(MedicalReports medicalReports) {
        medicalReportsMapper.updateById(medicalReports);
    }

    public void deleteById(Integer id) {
        medicalReportsMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            medicalReportsMapper.deleteById(id);
        }
    }

    public MedicalReports selectById(Integer id) {
        return medicalReportsMapper.selectById(id);
    }

    public List<MedicalReports> selectAll(MedicalReports medicalReports) {
        return medicalReportsMapper.selectAll(medicalReports);
    }

    public PageInfo<MedicalReports> selectPage(MedicalReports medicalReports, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<MedicalReports> list = medicalReportsMapper.selectAll(medicalReports);
        return PageInfo.of(list);
    }
}
