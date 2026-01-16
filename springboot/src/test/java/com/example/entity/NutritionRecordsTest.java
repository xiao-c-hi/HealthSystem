package com.example.entity;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class NutritionRecordsTest {

    // ID 属性测试
    @Test
    void testIdGetterSetter () {
        NutritionRecords record = new NutritionRecords ();
        record.setId (101);
        assertEquals (101, record.getId (), "ID 属性读写测试失败");
    }

    // 用户 ID 属性测试
    @Test
    void testUserIdGetterSetter () {
        NutritionRecords record = new NutritionRecords ();
        record.setUserId (2023);
        assertEquals (2023, record.getUserId (), "用户 ID 属性读写测试失败");
    }

    // 营养素名称测试
    @Test
    void testNutrientNameGetterSetter () {
        NutritionRecords record = new NutritionRecords ();
        record.setNutrientName ("蛋白质");
        assertEquals ("蛋白质", record.getNutrientName (), "营养素名称属性读写测试失败");
    }

    // 皮肤管理状态测试（正向）
    @Test
    void testSkinManagementTrue () {
        NutritionRecords record = new NutritionRecords ();
        record.setSkinManagement (true);
        assertTrue (record.getSkinManagement (), "皮肤管理状态设为 true 时验证失败");
    }

    // 皮肤管理状态测试（反向）
    @Test
    void testSkinManagementFalse () {
        NutritionRecords record = new NutritionRecords ();
        record.setSkinManagement (false);
        assertFalse (record.getSkinManagement (), "皮肤管理状态设为 false 时验证失败");
    }

    // 身材管理状态测试
    @Test
    void testBodyShapeManagement () {
        NutritionRecords record = new NutritionRecords ();
        record.setBodyShapeManagement (true);
        assertTrue (record.getBodyShapeManagement (), "身材管理状态测试失败");
    }

    // 精力 / 疲劳状态测试
    @Test
    void testEnergyFatigue () {
        NutritionRecords record = new NutritionRecords ();
        record.setEnergyFatigue (false);
        assertFalse (record.getEnergyFatigue (), "精力 / 疲劳状态测试失败");
    }

    // 睡眠质量状态测试
    @Test
    void testSleepQuality () {
        NutritionRecords record = new NutritionRecords ();
        record.setSleepQuality (true);
        assertTrue (record.getSleepQuality (), "睡眠质量状态测试失败");
    }

    // 免疫力状态测试
    @Test
    void testImmunity () {
        NutritionRecords record = new NutritionRecords ();
        record.setImmunity (false);
        assertFalse (record.getImmunity (), "免疫力状态测试失败");
    }

    // 胃肠道功能状态测试
    @Test
    void testGastrointestinalFunction () {
        NutritionRecords record = new NutritionRecords ();
        record.setGastrointestinalFunction (true);
        assertTrue (record.getGastrointestinalFunction (), "胃肠道功能状态测试失败");
    }

    // 脑力 / 注意力状态测试
    @Test
    void testBrainAttention () {
        NutritionRecords record = new NutritionRecords ();
        record.setBrainAttention (false);
        assertFalse (record.getBrainAttention (), "脑力 / 注意力状态测试失败");
    }

    // 情绪 / 压力状态测试
    @Test
    void testEmotionStress () {
        NutritionRecords record = new NutritionRecords ();
        record.setEmotionStress (true);
        assertTrue (record.getEmotionStress (), "情绪 / 压力状态测试失败");
    }

    // 眼睛 / 视力状态测试
    @Test
    void testEyeVision () {
        NutritionRecords record = new NutritionRecords ();
        record.setEyeVision (false);
        assertFalse (record.getEyeVision (), "眼睛 / 视力状态测试失败");
    }

    // 运动恢复状态测试
    @Test
    void testExerciseRecovery () {
        NutritionRecords record = new NutritionRecords ();
        record.setExerciseRecovery (true);
        assertTrue (record.getExerciseRecovery (), "运动恢复状态测试失败");
    }

    // 骨骼关节状态测试
    @Test
    void testBoneJoint () {
        NutritionRecords record = new NutritionRecords ();
        record.setBoneJoint (false);
        assertFalse (record.getBoneJoint (), "骨骼关节状态测试失败");
    }

    // 记录日期测试
    @Test
    void testDateSetterGetter () {
        NutritionRecords record = new NutritionRecords ();
        record.setDate ("2023-11-05");
        assertEquals ("2023-11-05", record.getDate (), "记录日期属性测试失败");
    }

    // 用户名测试
    @Test
    void testUserNameSetterGetter () {
        NutritionRecords record = new NutritionRecords ();
        record.setUserName ("健康达人");
        assertEquals ("健康达人", record.getUserName (), "用户名属性测试失败");
    }

    // 全属性组合测试
    @Test
    void testAllPropertiesCombination () {
        NutritionRecords record = new NutritionRecords ();

        // 设置所有属性值
        record.setId (1001);
        record.setUserId (101);
        record.setNutrientName ("维生素 D");
        record.setSkinManagement (true);
        record.setBodyShapeManagement (false);
        record.setEnergyFatigue (true);
        record.setSleepQuality (false);
        record.setImmunity (true);
        record.setGastrointestinalFunction (false);
        record.setBrainAttention (true);
        record.setEmotionStress (false);
        record.setEyeVision (true);
        record.setExerciseRecovery (false);
        record.setBoneJoint (true);
        record.setDate ("2023-12-31");
        record.setUserName ("营养研究员");

        // 验证所有属性值
        assertEquals (1001, record.getId (), "ID 属性验证失败");
        assertEquals (101, record.getUserId (), "用户 ID 属性验证失败");
        assertEquals ("维生素 D", record.getNutrientName (), "营养素名称属性验证失败");
        assertTrue (record.getSkinManagement (), "皮肤管理状态验证失败");
        assertFalse (record.getBodyShapeManagement (), "身材管理状态验证失败");
        assertTrue (record.getEnergyFatigue (), "精力 / 疲劳状态验证失败");
        assertFalse (record.getSleepQuality (), "睡眠质量状态验证失败");
        assertTrue (record.getImmunity (), "免疫力状态验证失败");
        assertFalse (record.getGastrointestinalFunction (), "胃肠道功能状态验证失败");
        assertTrue (record.getBrainAttention (), "脑力 / 注意力状态验证失败");
        assertFalse (record.getEmotionStress (), "情绪 / 压力状态验证失败");
        assertTrue (record.getEyeVision (), "眼睛 / 视力状态验证失败");
        assertFalse (record.getExerciseRecovery (), "运动恢复状态验证失败");
        assertTrue (record.getBoneJoint (), "骨骼关节状态验证失败");
        assertEquals ("2023-12-31", record.getDate (), "记录日期属性验证失败");
        assertEquals ("营养研究员", record.getUserName (), "用户名属性验证失败");
    }
}