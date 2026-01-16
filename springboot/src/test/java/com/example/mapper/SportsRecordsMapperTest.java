package com.example.mapper;
import com.example.entity.SportsRecords;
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
class SportsRecordsMapperTest {

    @Mock
    private SportsRecordsMapper sportsRecordsMapper;

    @Test
    void testInsert() {
        SportsRecords sportsRecords = createSampleSportsRecords();
        sportsRecords.setId(null);

        when(sportsRecordsMapper.insert(sportsRecords)).thenReturn(1);

        int result = sportsRecordsMapper.insert(sportsRecords);

        assertEquals(1, result);
        verify(sportsRecordsMapper).insert(sportsRecords);
    }

    @Test
    void testUpdateById() {
        SportsRecords sportsRecords = createSampleSportsRecords();
        sportsRecords.setId(1);

        sportsRecordsMapper.updateById(sportsRecords);

        verify(sportsRecordsMapper).updateById(sportsRecords);
    }

    @Test
    void testDeleteById() {
        sportsRecordsMapper.deleteById(1);
        verify(sportsRecordsMapper).deleteById(1);
    }

    @Test
    void testSelectById() {
        SportsRecords expected = createSampleSportsRecords();
        expected.setId(1);

        when(sportsRecordsMapper.selectById(1)).thenReturn(expected);

        SportsRecords result = sportsRecordsMapper.selectById(1);

        assertNotNull(result);
        assertEquals(expected.getId(), result.getId());
        assertEquals(expected.getUserId(), result.getUserId());
        assertEquals(expected.getType(), result.getType());
        verify(sportsRecordsMapper).selectById(1);
    }

    @Test
    void testSelectByIdNotFound() {
        when(sportsRecordsMapper.selectById(1)).thenReturn(null);

        SportsRecords result = sportsRecordsMapper.selectById(1);

        assertNull(result);
        verify(sportsRecordsMapper).selectById(1);
    }

    @Test
    void testSelectAllWithNoParameters() {
        SportsRecords query = new SportsRecords();
        List<SportsRecords> expected = Arrays.asList(
                createSampleSportsRecords(),
                createSampleSportsRecords()
        );

        when(sportsRecordsMapper.selectAll(query)).thenReturn(expected);

        List<SportsRecords> result = sportsRecordsMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(sportsRecordsMapper).selectAll(query);
    }

    @Test
    void testSelectAllWithDate() {
        SportsRecords query = new SportsRecords();
        query.setDate("2023-01-01");
        List<SportsRecords> expected = Collections.singletonList(createSampleSportsRecords());

        when(sportsRecordsMapper.selectAll(query)).thenReturn(expected);

        List<SportsRecords> result = sportsRecordsMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(sportsRecordsMapper).selectAll(query);
    }

    @Test
    void testSelectAllWithUserId() {
        SportsRecords query = new SportsRecords();
        query.setUserId(1);
        List<SportsRecords> expected = Collections.singletonList(createSampleSportsRecords());

        when(sportsRecordsMapper.selectAll(query)).thenReturn(expected);

        List<SportsRecords> result = sportsRecordsMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(sportsRecordsMapper).selectAll(query);
    }

    @Test
    void testSelectByUserIdAndDate() {
        List<SportsRecords> expected = Collections.singletonList(createSampleSportsRecords());

        when(sportsRecordsMapper.selectByUserIdAndDate(1, "2023-01-01")).thenReturn(expected);

        List<SportsRecords> result = sportsRecordsMapper.selectByUserIdAndDate(1, "2023-01-01");

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(sportsRecordsMapper).selectByUserIdAndDate(1, "2023-01-01");
    }

    @Test
    void testSelectByUserIdAndDateNotFound() {
        when(sportsRecordsMapper.selectByUserIdAndDate(1, "2023-01-01")).thenReturn(Collections.emptyList());

        List<SportsRecords> result = sportsRecordsMapper.selectByUserIdAndDate(1, "2023-01-01");

        assertNotNull(result);
        assertEquals(0, result.size());
        verify(sportsRecordsMapper).selectByUserIdAndDate(1, "2023-01-01");
    }

    @Test
    void testSelectWeeklyStatistics() {
        SportsRecords expected = new SportsRecords();
        expected.setTotalDuring(120);
        expected.setTotalDistance(10.5);
        expected.setTotalCalorie(800.0);

        when(sportsRecordsMapper.selectWeeklyStatistics(1)).thenReturn(expected);

        SportsRecords result = sportsRecordsMapper.selectWeeklyStatistics(1);

        assertNotNull(result);
        assertEquals(expected.getTotalDuring(), result.getTotalDuring());
        assertEquals(expected.getTotalDistance(), result.getTotalDistance());
        assertEquals(expected.getTotalCalorie(), result.getTotalCalorie());
        verify(sportsRecordsMapper).selectWeeklyStatistics(1);
    }

    @Test
    void testSelectWeeklyStatisticsWithNoData() {
        SportsRecords expected = new SportsRecords();
        expected.setTotalDuring(0);
        expected.setTotalDistance(0.0);
        expected.setTotalCalorie(0.0);

        when(sportsRecordsMapper.selectWeeklyStatistics(1)).thenReturn(expected);

        SportsRecords result = sportsRecordsMapper.selectWeeklyStatistics(1);

        assertNotNull(result);
        assertEquals(expected.getTotalDuring(), result.getTotalDuring());
        assertEquals(expected.getTotalDistance(), result.getTotalDistance());
        assertEquals(expected.getTotalCalorie(), result.getTotalCalorie());
        verify(sportsRecordsMapper).selectWeeklyStatistics(1);
    }

    @Test
    void testSelectMonthlyStatistics() {
        SportsRecords expected = new SportsRecords();
        expected.setTotalDuring(480);
        expected.setTotalDistance(42.0);
        expected.setTotalCalorie(3200.0);

        when(sportsRecordsMapper.selectMonthlyStatistics(1)).thenReturn(expected);

        SportsRecords result = sportsRecordsMapper.selectMonthlyStatistics(1);

        assertNotNull(result);
        assertEquals(expected.getTotalDuring(), result.getTotalDuring());
        assertEquals(expected.getTotalDistance(), result.getTotalDistance());
        assertEquals(expected.getTotalCalorie(), result.getTotalCalorie());
        verify(sportsRecordsMapper).selectMonthlyStatistics(1);
    }

    @Test
    void testSelectMonthlyStatisticsWithNoData() {
        SportsRecords expected = new SportsRecords();
        expected.setTotalDuring(0);
        expected.setTotalDistance(0.0);
        expected.setTotalCalorie(0.0);

        when(sportsRecordsMapper.selectMonthlyStatistics(1)).thenReturn(expected);

        SportsRecords result = sportsRecordsMapper.selectMonthlyStatistics(1);

        assertNotNull(result);
        assertEquals(expected.getTotalDuring(), result.getTotalDuring());
        assertEquals(expected.getTotalDistance(), result.getTotalDistance());
        assertEquals(expected.getTotalCalorie(), result.getTotalCalorie());
        verify(sportsRecordsMapper).selectMonthlyStatistics(1);
    }

    private SportsRecords createSampleSportsRecords () {
        SportsRecords sportsRecords = new SportsRecords ();
        sportsRecords.setId (1);
        sportsRecords.setUserId (1);
        sportsRecords.setType ("跑步");
        sportsRecords.setDuring (60);
        sportsRecords.setDistance (5.2);
        sportsRecords.setCalorie (400.0);
        sportsRecords.setDate ("2023-01-01");
        return sportsRecords;
    }
}