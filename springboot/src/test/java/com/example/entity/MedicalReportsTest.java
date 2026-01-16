package com.example.entity;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MedicalReportsTest {

    @Test
    void testIdGetterSetter () {
        MedicalReports report = new MedicalReports ();
        report.setId (1);
        assertEquals (1, report.getId (), "ID 属性读写测试失败");
    }

    @Test
    void testUserIdGetterSetter () {
        MedicalReports report = new MedicalReports ();
        report.setUserId (1001);
        assertEquals (1001, report.getUserId (), "用户 ID 属性读写测试失败");
    }

    @Test
    void testFileNameGetterSetter () {
        MedicalReports report = new MedicalReports ();
        report.setFileName ("体检报告 2023.pdf");
        assertEquals ("体检报告 2023.pdf", report.getFileName (), "文件名属性读写测试失败");
    }

    @Test
    void testFilePathGetterSetter () {
        MedicalReports report = new MedicalReports ();
        report.setFilePath ("/upload/medical/2023/1001/");
        assertEquals ("/upload/medical/2023/1001/", report.getFilePath (), "文件存储路径属性读写测试失败");
    }

    @Test
    void testDateGetterSetter () {
        MedicalReports report = new MedicalReports ();
        report.setDate ("2023-11-15");
        assertEquals ("2023-11-15", report.getDate (), "上传日期属性读写测试失败");
    }

    @Test
    void testUserNameGetterSetter () {
        MedicalReports report = new MedicalReports ();
        report.setUserName ("张三");
        assertEquals ("张三", report.getUserName (), "用户名属性读写测试失败");
    }

    @Test
    void testAllPropertiesCombination () {
        MedicalReports report = new MedicalReports ();
        report.setId (1);
        report.setUserId (1001);
        report.setFileName ("体检报告 2023.pdf");
        report.setFilePath ("/upload/medical/2023/1001/");
        report.setDate ("2023-11-15");
        report.setUserName ("张三");

        assertEquals (1, report.getId (), "ID 属性验证失败");
        assertEquals (1001, report.getUserId (), "用户 ID 属性验证失败");
        assertEquals ("体检报告 2023.pdf", report.getFileName (), "文件名属性验证失败");
        assertEquals ("/upload/medical/2023/1001/", report.getFilePath (), "文件存储路径属性验证失败");
        assertEquals ("2023-11-15", report.getDate (), "上传日期属性验证失败");
        assertEquals ("张三", report.getUserName (), "用户名属性验证失败");
    }
}