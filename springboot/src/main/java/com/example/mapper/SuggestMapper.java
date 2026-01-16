package com.example.mapper;

import com.example.entity.Suggest;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface SuggestMapper {

    int insert(Suggest suggest);

    @Update("update suggest set read_count = read_count + 1 where id = #{id}")
    void updateReadCountById(Integer id);

    void deleteById(Integer id);

    @Select(" select suggest.*, user.name as userName, user.avatar as userAvatar from `suggest`" +
            "left join user on `suggest`.user_id = user.id where suggest.id = #{id}")
    Suggest selectById(Integer id);

    List<Suggest> selectAll(Suggest suggest);

    void updateById(Suggest suggest);
}
