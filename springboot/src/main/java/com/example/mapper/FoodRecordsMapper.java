package com.example.mapper;

import com.example.entity.FoodRecords;
import com.example.entity.NutritionSummary;
import com.example.entity.SportsRecords;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface FoodRecordsMapper {

    int insert(FoodRecords foodRecords);

    void updateById(FoodRecords foodRecords);

    void deleteById(Integer id);

    @Select("select * from `food_records` where id = #{id}")
    FoodRecords selectById(Integer id);

    List<FoodRecords> selectAll(FoodRecords foodRecords);

    NutritionSummary getDailyNutritionSummary(Integer userId,
                                              String date);

    @Select("select * from `food_records` where user_id = #{userId} and date = #{date}")
    List<FoodRecords> selectByUserIdAndDate(@Param("userId") Integer userId, @Param("date") String date);
}
