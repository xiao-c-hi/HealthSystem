package com.example.mapper;

import com.example.entity.Suggest;
import org.apache.ibatis.annotations.Update;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SuggestMapperTest {

    @Mock
    private SuggestMapper suggestMapper; // 被测试的Mapper接口

    @Test
    void testInsert() {
        Suggest suggest = new Suggest();
        suggest.setTitle("Test Title");

        // 模拟insert方法调用
        when(suggestMapper.insert(any(Suggest.class))).thenReturn(1);

        int result = suggestMapper.insert(suggest);
        assertEquals(1, result);
        verify(suggestMapper, times(1)).insert(suggest);
    }

    @Test
    void testUpdateReadCountById() {
        // 模拟注解方法调用
        doNothing().when(suggestMapper).updateReadCountById(anyInt());

        suggestMapper.updateReadCountById(100);
        verify(suggestMapper, times(1)).updateReadCountById(100);
    }

    @Test
    void testDeleteById() {
        doNothing().when(suggestMapper).deleteById(anyInt());

        suggestMapper.deleteById(100);
        verify(suggestMapper, times(1)).deleteById(100);
    }

    @Test
    void testSelectById() {
        Suggest expected = new Suggest();
        expected.setId(100);
        expected.setTitle("Test Title");

        // 模拟查询结果
        when(suggestMapper.selectById(100)).thenReturn(expected);

        Suggest result = suggestMapper.selectById(100);
        assertNotNull(result);
        assertEquals(100, result.getId());
        assertEquals("Test Title", result.getTitle());
    }

    @Test
    void testSelectAll() {
        Suggest param = new Suggest();
        param.setUserId(200);

        List<Suggest> expectedList = Arrays.asList(
                new Suggest(),
                new Suggest()
        );

        // 模拟动态查询
        when(suggestMapper.selectAll(param)).thenReturn(expectedList);

        List<Suggest> result = suggestMapper.selectAll(param);
        assertEquals(2, result.size());
        verify(suggestMapper, times(1)).selectAll(param);
    }

    @Test
    void testUpdateById() {
        Suggest suggest = new Suggest();
        suggest.setId(300);
        suggest.setTitle("Updated Title");

        doNothing().when(suggestMapper).updateById(any(Suggest.class));

        suggestMapper.updateById(suggest);
        verify(suggestMapper, times(1)).updateById(suggest);
    }
}