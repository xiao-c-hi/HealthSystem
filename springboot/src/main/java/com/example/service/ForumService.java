package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.Forum;
import com.example.mapper.ForumMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务层方法
 */
@Service
public class ForumService {

    @Resource
    private ForumMapper forumMapper;

    public void add(Forum forum) {
        forum.setTime(DateUtil.now());
        forumMapper.insert(forum);
    }

    public void updateById(Forum forum) {
        forumMapper.updateById(forum);
    }

    public void deleteById(Integer id) {
        forumMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            forumMapper.deleteById(id);
        }
    }

    public List<Forum> selectAll(Forum forum) {
        return forumMapper.selectAll(forum);
    }

    public PageInfo<Forum> selectPage(Forum forum, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Forum> list = forumMapper.selectAll(forum);

        // 新增：处理阅读量为null的情况
        for (Forum item : list) {
            // 确保阅读量不为null
            if (item.getReadCount() == null) {
                item.setReadCount(0);
            }
        }

        return PageInfo.of(list);
    }

    public Forum selectById(Integer id){
        forumMapper.updateReadCountById(id);
        return  forumMapper.selectById(id);
    }

}
