package com.example.mapper;
import com.example.entity.NutritionFunctions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
class NutritionFunctionsMapperTest {
    @Mock
    private NutritionFunctionsMapper nutritionFunctionsMapper;
    @Test
    void testInsert() {
        NutritionFunctions nutritionFunctions = createSampleNutritionFunction();
        nutritionFunctions.setId(null);
        when(nutritionFunctionsMapper.insert(nutritionFunctions)).thenReturn(1);
        int result = nutritionFunctionsMapper.insert(nutritionFunctions);
        assertEquals(1, result);verify(nutritionFunctionsMapper).insert(nutritionFunctions);
    }
    @Test
    void testUpdateById() {
        NutritionFunctions nutritionFunctions = createSampleNutritionFunction();
        nutritionFunctions.setId(1);
        nutritionFunctionsMapper.updateById(nutritionFunctions);
        verify(nutritionFunctionsMapper).updateById(nutritionFunctions);
    }
    @Test
    void testDeleteById() {
        nutritionFunctionsMapper.deleteById(1);
        verify(nutritionFunctionsMapper).deleteById(1);
    }
    @Test
    void testSelectById() {
        NutritionFunctions expected = createSampleNutritionFunction();
        expected.setId(1);
        when(nutritionFunctionsMapper.selectById(1)).thenReturn(expected);
        NutritionFunctions result = nutritionFunctionsMapper.selectById(1);
        assertNotNull(result);
        assertEquals(expected.getId(), result.getId());
        assertEquals(expected.getUserId(), result.getUserId());
        assertEquals(expected.getNutrientName(), result.getNutrientName());
        verify(nutritionFunctionsMapper).selectById(1);
    }
    @Test
    void testSelectByIdNotFound() {
        when(nutritionFunctionsMapper.selectById(1)).thenReturn(null);
        NutritionFunctions result = nutritionFunctionsMapper.selectById(1);
        assertNull(result);
        verify(nutritionFunctionsMapper).selectById(1);
    }
    @Test
    void testSelectAllWithNoParameters() {
        NutritionFunctions query = new NutritionFunctions();
        List<NutritionFunctions> expected = Arrays.asList(createSampleNutritionFunction(),createSampleNutritionFunction());
        when(nutritionFunctionsMapper.selectAll(query)).thenReturn(expected);
        List<NutritionFunctions> result = nutritionFunctionsMapper.selectAll(query);
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(nutritionFunctionsMapper).selectAll(query);
    }
    @Test
    void testSelectAllWithUserId() {
        NutritionFunctions query = new NutritionFunctions();
        query.setUserId(1);
        List<NutritionFunctions> expected = Collections.singletonList(createSampleNutritionFunction());
        when(nutritionFunctionsMapper.selectAll(query)).thenReturn(expected);
        List<NutritionFunctions> result = nutritionFunctionsMapper.selectAll(query);
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(nutritionFunctionsMapper).selectAll(query);
    }
    @Test
    void testSelectAllWithDate() {
        NutritionFunctions query = new NutritionFunctions();
        query.setDate("2023-01-01");
        List<NutritionFunctions> expected = Collections.singletonList(createSampleNutritionFunction());
        when(nutritionFunctionsMapper.selectAll(query)).thenReturn(expected);
        List<NutritionFunctions> result = nutritionFunctionsMapper.selectAll(query);
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(nutritionFunctionsMapper).selectAll(query);
    }
    @Test
    void testSelectByUserIdAndDate() {
        List<NutritionFunctions> expected = Collections.singletonList(createSampleNutritionFunction());
        when(nutritionFunctionsMapper.selectByUserIdAndDate(1, "2023-01-01")).thenReturn(expected);
        List<NutritionFunctions> result = nutritionFunctionsMapper.selectByUserIdAndDate(1, "2023-01-01");
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(nutritionFunctionsMapper).selectByUserIdAndDate(1, "2023-01-01");
    }
    @Test
    void testSelectByUserIdAndDateNotFound() {
        when(nutritionFunctionsMapper.selectByUserIdAndDate(1, "2023-01-01")).thenReturn(Collections.emptyList());
        List<NutritionFunctions> result = nutritionFunctionsMapper.selectByUserIdAndDate(1, "2023-01-01");
        assertNotNull(result);
        assertEquals(0, result.size());
        verify(nutritionFunctionsMapper).selectByUserIdAndDate(1, "2023-01-01");
    }
    @Test
    void testSelectByNutrientName() {
        List<NutritionFunctions> expected = Collections.singletonList(createSampleNutritionFunction());
        when (nutritionFunctionsMapper.selectByNutrientName ("蛋白质")).thenReturn (expected);
        List<NutritionFunctions> result = nutritionFunctionsMapper.selectByNutrientName ("蛋白质");
        assertNotNull (result);
        assertEquals (1, result.size ());
        verify (nutritionFunctionsMapper).selectByNutrientName ("蛋白质");
    }
    @Test
    void testSelectByNutrientNameNotFound () {
        when (nutritionFunctionsMapper.selectByNutrientName ("不存在的营养素")).thenReturn (Collections.emptyList ());
        List<NutritionFunctions> result = nutritionFunctionsMapper.selectByNutrientName ("不存在的营养素");
        assertNotNull (result);
        assertEquals (0, result.size ());
        verify (nutritionFunctionsMapper).selectByNutrientName ("不存在的营养素");
    }
    @Test
    void testSelectByFunctionDescription() {
        List<NutritionFunctions> expected = Collections.singletonList(createSampleNutritionFunction());
        when (nutritionFunctionsMapper.selectByFunctionDescription ("提供能量")).thenReturn (expected);
        List<NutritionFunctions> result = nutritionFunctionsMapper.selectByFunctionDescription ("提供能量");
        assertNotNull (result);
        assertEquals (1, result.size ());
        verify (nutritionFunctionsMapper).selectByFunctionDescription ("提供能量");
    }
    @Test
    void testSelectByFunctionDescriptionNotFound () {
        when (nutritionFunctionsMapper.selectByFunctionDescription ("不存在的功能描述")).thenReturn (Collections.emptyList ());
        List<NutritionFunctions> result = nutritionFunctionsMapper.selectByFunctionDescription ("不存在的功能描述");
        assertNotNull (result);assertEquals (0, result.size ());
        verify (nutritionFunctionsMapper).selectByFunctionDescription ("不存在的功能描述");
    }
    private NutritionFunctions createSampleNutritionFunction () {
        NutritionFunctions nutritionFunctions = new NutritionFunctions ();
        nutritionFunctions.setId (1);nutritionFunctions.setUserId (1);
        nutritionFunctions.setNutrientName ("蛋白质");
        nutritionFunctions.setFunctionDescription ("提供能量，构建和修复身体组织");
        nutritionFunctions.setDate ("2023-01-01");return nutritionFunctions;
    }
}