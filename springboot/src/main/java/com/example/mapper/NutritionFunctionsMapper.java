package com.example.mapper;

import com.example.entity.NutritionFunctions;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface NutritionFunctionsMapper {

    int insert(NutritionFunctions nutritionFunctions);

    void updateById(NutritionFunctions nutritionFunctions);

    void deleteById(Integer id);

    @Select("select * from `nutrition_functions` where id = #{id}")
    NutritionFunctions selectById(Integer id);

    List<NutritionFunctions> selectAll(NutritionFunctions nutritionFunctions);

    @Select("select * from `nutrition_functions` where user_id = #{userId} and date = #{date}")
    List<NutritionFunctions> selectByUserIdAndDate(@Param("userId") Integer userId, @Param("date") String date);

    /**
     * 根据营养素名称查询记录
     */
    List<NutritionFunctions> selectByNutrientName(@Param("nutrientName") String nutrientName);

    /**
     * 根据作用描述查询记录
     */
    List<NutritionFunctions> selectByFunctionDescription(@Param("functionDescription") String functionDescription);
}
