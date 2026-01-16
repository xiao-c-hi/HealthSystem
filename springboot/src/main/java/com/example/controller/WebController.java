package com.example.controller;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.Dict;
import com.example.common.Result;
import com.example.common.enums.RoleEnum;
import com.example.entity.*;
import com.example.mapper.BodyRecordsMapper;
import com.example.mapper.FoodRecordsMapper;
import com.example.mapper.NutritionFunctionsMapper;
import com.example.mapper.SportsRecordsMapper;
import com.example.service.AdminService;
import com.example.service.NutritionFunctionsService;
import com.example.service.UserService;
import com.example.utils.TokenUtils;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
public class WebController {

    @Resource
    private AdminService adminService;

    @Resource
    private UserService userService;

    @Resource
    private BodyRecordsMapper bodyRecordsMapper;

    @Resource
    private SportsRecordsMapper sportsRecordsMapper;

    @Resource
    private NutritionFunctionsService nutritionFunctionsService;
    @Autowired
    private FoodRecordsMapper foodRecordsMapper;

    /**
     * 默认请求接口
     */
    @GetMapping("/")
    public Result hello () {
        return Result.success();
    }

    /**
     * 登录
     */
    @PostMapping("/login")
    public Result login(@RequestBody Account account) {
        Account loginAccount = null;
        if (RoleEnum.ADMIN.name().equals(account.getRole())) {
            loginAccount = adminService.login(account);
        }else if(RoleEnum.USER.name().equals(account.getRole())){
            loginAccount=userService.login(account);
        }
        return Result.success(loginAccount);
    }

    /**
     * 注册
     */
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        userService.add(user);
        return Result.success();
    }

    /**
     * 修改密码
     */
    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody Account account) {
        if (RoleEnum.ADMIN.name().equals(account.getRole())) {
            adminService.updatePassword(account);
        } else if (RoleEnum.USER.name().equals(account.getRole())) {
            userService.updatePassword(account);
        }
        return Result.success();
    }

    @GetMapping("/selectLine1")
    public Result selectLine1() {
        Account currentUser = TokenUtils.getCurrentUser();
        Date date = new Date();
        DateTime startTime = DateUtil.offsetDay(date, -7);
        List<DateTime> dateTimeRange = DateUtil.rangeToList(startTime, date, DateField.DAY_OF_YEAR);
        List<String> dateStrList = dateTimeRange.stream().map(DateUtil::formatDate).toList();
        List<Double> list = new ArrayList<>();
        for (String day : dateStrList) {
            BodyRecords bodyRecords = bodyRecordsMapper.selectByUserIdAndDate(currentUser.getId(), day);
            if (bodyRecords == null) {
                list.add(0D);
            } else {
                list.add(bodyRecords.getDerivedData());
            }
        }
        Dict dict = Dict.create().set("date", dateStrList.stream().map(d -> d.substring(6)).toList()).set("Derived data", list);
        return Result.success(dict);
    }

    @GetMapping("/selectLine2")
    public Result selectLine2() {
        Account currentUser = TokenUtils.getCurrentUser();
        Date date = new Date();
        DateTime startTime = DateUtil.offsetDay(date, -7);
        List<DateTime> dateTimeRange = DateUtil.rangeToList(startTime, date, DateField.DAY_OF_YEAR);
        List<String> dateStrList = dateTimeRange.stream().map(DateUtil::formatDate).toList();
        List<Double> list = new ArrayList<>();
        for (String day : dateStrList) {
            BodyRecords bodyRecords = bodyRecordsMapper.selectByUserIdAndDate(currentUser.getId(), day);
            if (bodyRecords == null) {
                list.add(0D);
            } else {
                list.add(bodyRecords.getBMI());
            }
        }
        Dict dict = Dict.create().set("date", dateStrList.stream().map(d -> d.substring(6)).toList()).set("BMI", list);
        return Result.success(dict);
    }

    @GetMapping("/selectLine3")
    public Result selectLine3() {
        Account currentUser = TokenUtils.getCurrentUser();
        Date date = new Date();
        DateTime startTime = DateUtil.offsetDay(date, -7);
        List<DateTime> dateTimeRange = DateUtil.rangeToList(startTime, date, DateField.DAY_OF_YEAR);
        List<String> dateStrList = dateTimeRange.stream().map(DateUtil::formatDate).toList();
        List<Integer> duringList = new ArrayList<>();
        for (String day : dateStrList) {
            List<SportsRecords> sportsRecordsList = sportsRecordsMapper.selectByUserIdAndDate(currentUser.getId(), day);
            Integer during = sportsRecordsList.stream().map(SportsRecords::getDuring).reduce(Integer::sum).orElse(0);
            duringList.add(during);
        }
        Dict dict = Dict.create().set("date", dateStrList.stream().map(d -> d.substring(6)).toList()).set("during", duringList);
        return Result.success(dict);
    }

    // 今日记录情况
    @GetMapping("/selectRecord")
    public Result selectRecord() {
        Account currentUser = TokenUtils.getCurrentUser();
        String today = DateUtil.today();
        BodyRecords bodyRecords = bodyRecordsMapper.selectByUserIdAndDate(currentUser.getId(), today);
        List<FoodRecords> foodRecordsList = foodRecordsMapper.selectByUserIdAndDate(currentUser.getId(), today);
        List<SportsRecords> sportsRecordsList = sportsRecordsMapper.selectByUserIdAndDate(currentUser.getId(), today);
        Dict dict = Dict.create().set("body", bodyRecords != null).set("eating", !foodRecordsList.isEmpty())
                .set("sports", !sportsRecordsList.isEmpty());
        return Result.success(dict);
    }
}
