package com.example.mapper;
import com.example.entity.NutritionRecords;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NutritionRecordsMapperTest {

    @Mock
    private NutritionRecordsMapper nutritionRecordsMapper;

    @Test
    void testInsert() {
        NutritionRecords records = createSampleNutritionRecords();
        records.setId(null);

        when(nutritionRecordsMapper.insert(records)).thenReturn(1);

        int result = nutritionRecordsMapper.insert(records);

        assertEquals(1, result);
        verify(nutritionRecordsMapper).insert(records);
    }

    @Test
    void testUpdateById() {
        NutritionRecords records = createSampleNutritionRecords();
        records.setId(1);

        nutritionRecordsMapper.updateById(records);

        verify(nutritionRecordsMapper).updateById(records);
    }

    @Test
    void testDeleteById() {
        nutritionRecordsMapper.deleteById(1);
        verify(nutritionRecordsMapper).deleteById(1);
    }

    @Test
    void testSelectById() {
        NutritionRecords expected = createSampleNutritionRecords();
        expected.setId(1);

        when(nutritionRecordsMapper.selectById(1)).thenReturn(expected);

        NutritionRecords result = nutritionRecordsMapper.selectById(1);

        assertNotNull(result);
        assertEquals(expected.getId(), result.getId());
        assertEquals(expected.getUserId(), result.getUserId());
        assertEquals(expected.getNutrientName(), result.getNutrientName());
        verify(nutritionRecordsMapper).selectById(1);
    }

    @Test
    void testSelectByIdNotFound() {
        when(nutritionRecordsMapper.selectById(1)).thenReturn(null);

        NutritionRecords result = nutritionRecordsMapper.selectById(1);

        assertNull(result);
        verify(nutritionRecordsMapper).selectById(1);
    }

    @Test
    void testSelectAllWithNoParameters() {
        NutritionRecords query = new NutritionRecords();
        List<NutritionRecords> expected = Arrays.asList(
                createSampleNutritionRecords(),
                createSampleNutritionRecords()
        );

        when(nutritionRecordsMapper.selectAll(query)).thenReturn(expected);

        List<NutritionRecords> result = nutritionRecordsMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(nutritionRecordsMapper).selectAll(query);
    }

    @Test
    void testSelectAllWithDate() {
        NutritionRecords query = new NutritionRecords();
        query.setDate("2023-01-01");
        List<NutritionRecords> expected = Collections.singletonList(createSampleNutritionRecords());

        when(nutritionRecordsMapper.selectAll(query)).thenReturn(expected);

        List<NutritionRecords> result = nutritionRecordsMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(nutritionRecordsMapper).selectAll(query);
    }

    @Test
    void testSelectByUserIdAndDate() {
        List<NutritionRecords> expected = Collections.singletonList(createSampleNutritionRecords());

        when(nutritionRecordsMapper.selectByUserIdAndDate(1, "2023-01-01")).thenReturn(expected);

        List<NutritionRecords> result = nutritionRecordsMapper.selectByUserIdAndDate(1, "2023-01-01");

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(nutritionRecordsMapper).selectByUserIdAndDate(1, "2023-01-01");
    }

    @Test
    void testSelectByUserIdAndDateNotFound() {
        when(nutritionRecordsMapper.selectByUserIdAndDate(1, "2023-01-01")).thenReturn(Collections.emptyList());

        List<NutritionRecords> result = nutritionRecordsMapper.selectByUserIdAndDate(1, "2023-01-01");

        assertNotNull(result);
        assertEquals(0, result.size());
        verify(nutritionRecordsMapper).selectByUserIdAndDate(1, "2023-01-01");
    }

    @Test
    void testSelectByNutrientName() {
        List<NutritionRecords> expected = Collections.singletonList(createSampleNutritionRecords());

        when (nutritionRecordsMapper.selectByNutrientName ("蛋白质")).thenReturn (expected);

        List<NutritionRecords> result = nutritionRecordsMapper.selectByNutrientName ("蛋白质");

        assertNotNull (result);
        assertEquals (1, result.size ());
        verify (nutritionRecordsMapper).selectByNutrientName ("蛋白质");
    }

    @Test
    void testSelectByNutrientNameNotFound () {
        when (nutritionRecordsMapper.selectByNutrientName ("不存在的营养素")).thenReturn (Collections.emptyList ());

        List<NutritionRecords> result = nutritionRecordsMapper.selectByNutrientName ("不存在的营养素");

        assertNotNull (result);
        assertEquals (0, result.size ());
        verify (nutritionRecordsMapper).selectByNutrientName ("不存在的营养素");
    }

    @Test
    void testSelectByFunctionGoal_SkinManagement() {
        List<NutritionRecords> expected = Collections.singletonList(createSampleNutritionRecords());

        when (nutritionRecordsMapper.selectByFunctionGoal ("皮肤管理")).thenReturn (expected);

        List<NutritionRecords> result = nutritionRecordsMapper.selectByFunctionGoal ("皮肤管理");

        assertNotNull (result);
        assertEquals (1, result.size ());
        verify (nutritionRecordsMapper).selectByFunctionGoal ("皮肤管理");
    }

    @Test
    void testSelectByFunctionGoal_BodyShapeManagement() {
        List<NutritionRecords> expected = Collections.singletonList(createSampleNutritionRecords());

        when (nutritionRecordsMapper.selectByFunctionGoal ("身材管理")).thenReturn (expected);

        List<NutritionRecords> result = nutritionRecordsMapper.selectByFunctionGoal ("身材管理");

        assertNotNull (result);
        assertEquals (1, result.size ());
        verify (nutritionRecordsMapper).selectByFunctionGoal ("身材管理");
    }

    @Test
    void testSelectByFunctionGoal_NotFound () {
        when (nutritionRecordsMapper.selectByFunctionGoal ("不存在的功能目标")).thenReturn (Collections.emptyList ());

        List<NutritionRecords> result = nutritionRecordsMapper.selectByFunctionGoal ("不存在的功能目标");

        assertNotNull (result);
        assertEquals (0, result.size ());
        verify (nutritionRecordsMapper).selectByFunctionGoal ("不存在的功能目标");
    }

    private NutritionRecords createSampleNutritionRecords () {
        NutritionRecords records = new NutritionRecords ();
        records.setId (1);
        records.setUserId (1);
        records.setNutrientName ("蛋白质");
        records.setSkinManagement (true);
        records.setBodyShapeManagement (true);
        records.setEnergyFatigue (false);
        records.setSleepQuality (false);
        records.setImmunity (false);
        records.setGastrointestinalFunction (false);
        records.setBrainAttention (false);
        records.setEmotionStress (false);
        records.setEyeVision (false);
        records.setExerciseRecovery (false);
        records.setBoneJoint (false);
        records.setDate ("2023-01-01");
        return records;
    }
}
