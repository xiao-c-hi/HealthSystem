package com.example.mapper;

import com.example.entity.MedicalReports;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface MedicalReportsMapper {

    int insert(MedicalReports medicalReports);

    void updateById(MedicalReports medicalReports);

    void deleteById(Integer id);

    @Select("select * from `medical_reports` where id = #{id}")
    MedicalReports selectById(Integer id);

    List<MedicalReports> selectAll(MedicalReports medicalReports);

    @Select("select * from `medical_reports` where user_id = #{userId} and date = #{date}")
    List<MedicalReports> selectByUserIdAndDate(@Param("userId") Integer userId, @Param("date") String date);

}

