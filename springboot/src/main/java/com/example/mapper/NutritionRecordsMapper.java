package com.example.mapper;

import com.example.entity.NutritionRecords;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface NutritionRecordsMapper {

    int insert(NutritionRecords nutritionRecords);

    void updateById(NutritionRecords nutritionRecords);

    void deleteById(Integer id);

    @Select("select * from `nutrition_records` where id = #{id}")
    NutritionRecords selectById(Integer id);

    List<NutritionRecords> selectAll(NutritionRecords nutritionRecords);

    @Select("select * from `nutrition_records` where user_id = #{userId} and date = #{date}")
    List<NutritionRecords> selectByUserIdAndDate(@Param("userId") Integer userId, @Param("date") String date);

    /**
     * 根据营养素名称查询记录
     */
    List<NutritionRecords> selectByNutrientName(@Param("nutrientName") String nutrientName);

    /**
     * 根据功能目标查询记录
     */
    List<NutritionRecords> selectByFunctionGoal(@Param("functionGoal") String functionGoal);
}
