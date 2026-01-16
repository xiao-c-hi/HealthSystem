package com.example.entity;

public class NutritionRecords {

    /**ID */
    private Integer id;
    /**用户 */
    private Integer userId;
    /**营养素名称 */
    private String nutrientName;
    /**皮肤管理 */
    private Boolean skinManagement;
    /**身材管理 */
    private Boolean bodyShapeManagement;
    /**精力/疲劳 */
    private Boolean energyFatigue;
    /**睡眠 */
    private Boolean sleepQuality;
    /**免疫力 */
    private Boolean immunity;
    /**胃肠道功能 */
    private Boolean gastrointestinalFunction;
    /**脑力/注意力 */
    private Boolean brainAttention;
    /**情绪/压力 */
    private Boolean emotionStress;
    /**眼睛/视力 */
    private Boolean eyeVision;
    /**运动恢复 */
    private Boolean exerciseRecovery;
    /**骨骼关节 */
    private Boolean boneJoint;
    /**记录时间 */
    private String date;
    /**用户名*/
    private String userName;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getNutrientName() {
        return nutrientName;
    }

    public void setNutrientName(String nutrientName) {
        this.nutrientName = nutrientName;
    }

    public Boolean getSkinManagement() {
        return skinManagement;
    }

    public void setSkinManagement(Boolean skinManagement) {
        this.skinManagement = skinManagement;
    }

    public Boolean getBodyShapeManagement() {
        return bodyShapeManagement;
    }

    public void setBodyShapeManagement(Boolean bodyShapeManagement) {
        this.bodyShapeManagement = bodyShapeManagement;
    }

    public Boolean getEnergyFatigue() {
        return energyFatigue;
    }

    public void setEnergyFatigue(Boolean energyFatigue) {
        this.energyFatigue = energyFatigue;
    }

    public Boolean getSleepQuality() {
        return sleepQuality;
    }

    public void setSleepQuality(Boolean sleepQuality) {
        this.sleepQuality = sleepQuality;
    }

    public Boolean getImmunity() {
        return immunity;
    }

    public void setImmunity(Boolean immunity) {
        this.immunity = immunity;
    }

    public Boolean getGastrointestinalFunction() {
        return gastrointestinalFunction;
    }

    public void setGastrointestinalFunction(Boolean gastrointestinalFunction) {
        this.gastrointestinalFunction = gastrointestinalFunction;
    }

    public Boolean getBrainAttention() {
        return brainAttention;
    }

    public void setBrainAttention(Boolean brainAttention) {
        this.brainAttention = brainAttention;
    }

    public Boolean getEmotionStress() {
        return emotionStress;
    }

    public void setEmotionStress(Boolean emotionStress) {
        this.emotionStress = emotionStress;
    }

    public Boolean getEyeVision() {
        return eyeVision;
    }

    public void setEyeVision(Boolean eyeVision) {
        this.eyeVision = eyeVision;
    }

    public Boolean getExerciseRecovery() {
        return exerciseRecovery;
    }

    public void setExerciseRecovery(Boolean exerciseRecovery) {
        this.exerciseRecovery = exerciseRecovery;
    }

    public Boolean getBoneJoint() {
        return boneJoint;
    }

    public void setBoneJoint(Boolean boneJoint) {
        this.boneJoint = boneJoint;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
