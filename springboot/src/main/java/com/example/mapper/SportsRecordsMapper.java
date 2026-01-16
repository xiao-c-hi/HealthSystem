package com.example.mapper;

import com.example.entity.SportsRecords;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SportsRecordsMapper {

    int insert(SportsRecords sportsRecords);

    void updateById(SportsRecords sportsRecords);

    void deleteById(Integer id);

    @Select("select * from `sports_records` where id = #{id}")
    SportsRecords selectById(Integer id);

    List<SportsRecords> selectAll(SportsRecords sportsRecords);

    @Select("select * from `sports_records` where user_id = #{userId} and date = #{date}")
    List<SportsRecords> selectByUserIdAndDate(@Param("userId") Integer userId, @Param("date") String date);

    @Select("SELECT " +
            "COALESCE(SUM(during), 0) as totalDuring, " +
            "COALESCE(SUM(distance), 0) as totalDistance, " +
            "COALESCE(SUM(calorie), 0) as totalCalorie " +
            "FROM `sports_records` " +
            "WHERE user_id = #{userId} " +
            "AND YEARWEEK(date, 1) = YEARWEEK(CURDATE(), 1)")
    SportsRecords selectWeeklyStatistics(@Param("userId") Integer userId);

    @Select("SELECT " +
            "COALESCE(SUM(during), 0) as totalDuring, " +
            "COALESCE(SUM(distance), 0) as totalDistance, " +
            "COALESCE(SUM(calorie), 0) as totalCalorie " +
            "FROM `sports_records` " +
            "WHERE user_id = #{userId} " +
            "AND YEAR(date) = YEAR(CURDATE()) " +
            "AND MONTH(date) = MONTH(CURDATE())")
    SportsRecords selectMonthlyStatistics(@Param("userId") Integer userId);
}

