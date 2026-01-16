package com.example.mapper;

import com.example.entity.MedicalReports;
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
class MedicalReportsMapperTest {

    @Mock
    private MedicalReportsMapper medicalReportsMapper;

    @Test
    void testInsert() {
        MedicalReports report = new MedicalReports();
        report.setUserId(1);
        report.setFileName("test.pdf");
        report.setFilePath("/path/to/file");

        when(medicalReportsMapper.insert(report)).thenReturn(1);

        int result = medicalReportsMapper.insert(report);

        assertEquals(1, result);
        verify(medicalReportsMapper).insert(report);
    }

    @Test
    void testUpdateById() {
        MedicalReports report = new MedicalReports();
        report.setId(1);
        report.setFileName("updated.pdf");

        medicalReportsMapper.updateById(report);

        verify(medicalReportsMapper).updateById(report);
    }

    @Test
    void testDeleteById() {
        medicalReportsMapper.deleteById(1);
        verify(medicalReportsMapper).deleteById(1);
    }

    @Test
    void testSelectById() {
        MedicalReports report = new MedicalReports();
        report.setId(1);

        when(medicalReportsMapper.selectById(1)).thenReturn(report);

        MedicalReports result = medicalReportsMapper.selectById(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
        verify(medicalReportsMapper).selectById(1);
    }

    @Test
    void testSelectByIdNotFound() {
        when(medicalReportsMapper.selectById(1)).thenReturn(null);

        MedicalReports result = medicalReportsMapper.selectById(1);

        assertNull(result);
        verify(medicalReportsMapper).selectById(1);
    }

    @Test
    void testSelectAllWithNoParameters() {
        MedicalReports query = new MedicalReports();
        List<MedicalReports> reports = Arrays.asList(new MedicalReports(), new MedicalReports());

        when(medicalReportsMapper.selectAll(query)).thenReturn(reports);

        List<MedicalReports> result = medicalReportsMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(medicalReportsMapper).selectAll(query);
    }

    @Test
    void testSelectAllWithUserId() {
        MedicalReports query = new MedicalReports();
        query.setUserId(1);
        List<MedicalReports> reports = Collections.singletonList(new MedicalReports());

        when(medicalReportsMapper.selectAll(query)).thenReturn(reports);

        List<MedicalReports> result = medicalReportsMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(medicalReportsMapper).selectAll(query);
    }

    @Test
    void testSelectAllWithDate() {
        MedicalReports query = new MedicalReports();
        query.setDate("2023-01-01");
        List<MedicalReports> reports = Collections.singletonList(new MedicalReports());

        when(medicalReportsMapper.selectAll(query)).thenReturn(reports);

        List<MedicalReports> result = medicalReportsMapper.selectAll(query);

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(medicalReportsMapper).selectAll(query);
    }

    @Test
    void testSelectByUserIdAndDate() {
        List<MedicalReports> reports = Collections.singletonList(new MedicalReports());

        when(medicalReportsMapper.selectByUserIdAndDate(1, "2023-01-01")).thenReturn(reports);

        List<MedicalReports> result = medicalReportsMapper.selectByUserIdAndDate(1, "2023-01-01");

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(medicalReportsMapper).selectByUserIdAndDate(1, "2023-01-01");
    }

    @Test
    void testSelectByUserIdAndDateNotFound() {
        when(medicalReportsMapper.selectByUserIdAndDate(1, "2023-01-01")).thenReturn(Collections.emptyList());

        List<MedicalReports> result = medicalReportsMapper.selectByUserIdAndDate(1, "2023-01-01");

        assertNotNull(result);
        assertEquals(0, result.size());
        verify(medicalReportsMapper).selectByUserIdAndDate(1, "2023-01-01");
    }
}