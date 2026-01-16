package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Suggest;
import com.example.mapper.SuggestMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务层方法
 */
@Service
public class SuggestService {

    @Resource
    private SuggestMapper suggestMapper;

    public void add(Suggest suggest) {
        suggest.setTime(DateUtil.now());
        suggestMapper.insert(suggest);
    }

    public void updateById(Suggest suggest) {
        suggestMapper.updateById(suggest);
    }

    public void deleteById(Integer id) {
        suggestMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            suggestMapper.deleteById(id);
        }
    }

    public List<Suggest> selectAll(Suggest suggest) {
        return suggestMapper.selectAll(suggest);
    }

    public PageInfo<Suggest> selectPage(Suggest suggest, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Suggest> list = suggestMapper.selectAll(suggest);

        // 新增：处理阅读量为null的情况
        for (Suggest item : list) {
            // 确保阅读量不为null
            if (item.getReadCount() == null) {
                item.setReadCount(0);
            }
        }

        return PageInfo.of(list);
    }

    public Suggest selectById(Integer id){
        suggestMapper.updateReadCountById(id);
        return  suggestMapper.selectById(id);
    }

}
