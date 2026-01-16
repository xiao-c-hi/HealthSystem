package com.example.controller;

import com.example.common.Result;
import com.example.entity.Suggest;
import com.example.service.SuggestService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 前端请求接口
 */
@RestController
@RequestMapping("/suggest")
public class SuggestController {

    @Resource
    private SuggestService suggestService;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody Suggest suggest) {
        suggestService.add(suggest);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody Suggest suggest) {
        suggestService.updateById(suggest);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        suggestService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        suggestService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Suggest suggest = suggestService.selectById(id);
        return Result.success(suggest);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(Suggest suggest) {
        List<Suggest> list = suggestService.selectAll(suggest);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(Suggest suggest,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Suggest> pageInfo = suggestService.selectPage(suggest, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
