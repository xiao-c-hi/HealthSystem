package com.example.mapper;

import com.example.entity.DailyNutrientStandards;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface DailyNutrientStandardsMapper {

    int insert(DailyNutrientStandards dailyNutrientStandards);

    void updateById(DailyNutrientStandards dailyNutrientStandards);

    void deleteById(Integer id);

    @Select("select * from `daily_nutrient_standards` where id = #{id}")
    DailyNutrientStandards selectById(Integer id);

    List<DailyNutrientStandards> selectAll(DailyNutrientStandards dailyNutrientStandards);

    List<DailyNutrientStandards> selectByCondition(
            @Param("ageRange") String ageRange,
            @Param("gender") Integer gender,
            @Param("weight") Integer weight,
            @Param("height") Integer height
    );

    List<DailyNutrientStandards> selectByCondition2(
            @Param("ageRange") String ageRange,
            @Param("gender") Integer gender
    );
}