package com.example.entity;

public class BodyRecords {

    /**ID */
    private Integer id;
    /**用户ID */
    private Integer userId;
    /**身高(cm) */
    private Double height;
    /**体重(kg) */
    private Double weight;
    /**身体总水分(%) */
    private Double bodyWater;
    /**蛋白质(%) */
    private Double protein;
    /**脂肪(%) */
    private Double fat;
    /**肌肉(kg) */
    private Double muscle;
    /**基础代谢率(kcal) */
    private Double basalMetabolism;
    /**内脏脂肪等级 */
    private Integer visceralFat;
    /**记录日期 */
    private String recordDate;
    /**体脂率*/
    private  Double derivedData;
    /**BMI*/
    private Double BMI;
    /**身体分数*/
    private Double bodyScore;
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

    public Double getHeight() {

        return height;
    }

    public void setHeight(Double height) {

        this.height = height;
    }

    public Double getWeight() {

        return weight;
    }

    public void setWeight(Double weight) {

        this.weight = weight;
    }

    public Double getBodyWater() {

        return bodyWater;
    }

    public void setBodyWater(Double bodyWater) {

        this.bodyWater = bodyWater;
    }

    public Double getProtein() {

        return protein;
    }

    public void setProtein(Double protein) {

        this.protein = protein;
    }

    public Double getFat() {

        return fat;
    }

    public void setFat(Double fat) {

        this.fat = fat;
    }

    public Double getMuscle() {

        return muscle;
    }

    public void setMuscle(Double muscle) {

        this.muscle = muscle;
    }

    public Double getBasalMetabolism() {

        return basalMetabolism;
    }

    public void setBasalMetabolism(Double basalMetabolism) {

        this.basalMetabolism = basalMetabolism;
    }

    public Integer getVisceralFat() {

        return visceralFat;
    }

    public void setVisceralFat(Integer visceralFat) {

        this.visceralFat = visceralFat;
    }

    public String getRecordDate() {

        return recordDate;
    }

    public void setRecordDate(String recordDate) {

        this.recordDate = recordDate;
    }

    public String getUserName() {

        return userName;
    }

    public void setUserName(String userName) {

        this.userName = userName;
    }

    public Double getDerivedData() {

        return derivedData;
    }

    public void setDerivedData(Double derived_data) {

        this.derivedData = derived_data;
    }

    public Double getBMI() {

        return BMI;
    }

    public void setBMI(Double BMI) {

        this.BMI = BMI;
    }

    public Double getBodyScore() {
        return bodyScore;
    }

    public void setBodyScore(Double bodyScore) {
        this.bodyScore = bodyScore;
    }

    /**
     * 计算体脂率（Derived Data）
     * @return 体脂率（百分比）
     */
    public Double calculateDerivedData() {
        if (this.weight == null || this.fat == null) {
            return null;
        }

        // 体脂率 = 脂肪重量(kg) / 体重(kg) × 100%
        return (this.fat / this.weight) * 100;
    }

    /**
     * 计算 BMI
     * @return BMI
     */
    public Double calculateBMI() {
        if (this.height != null && this.weight != null && this.height > 0) {
            return this.weight / ((this.height / 100) * (this.height / 100));
        }
        return null;
    }

    /**
     * 计算身体分数
     * 综合考虑BMI和体脂率
     * @return 身体分数（0-100分）
     */
    public Double calculateBodyScore() {
        Double bmi = calculateBMI();
        Double bodyFatPercentage = calculateDerivedData();

        if (bmi == null || bodyFatPercentage == null) {
            return null;
        }

        // 各指标权重
        double bmiWeight = 0.6;
        double bodyFatWeight = 0.4;

        // 计算BMI得分
        double bmiScore;
        if (bmi >= 18.5 && bmi <= 23.9) {
            bmiScore = 100.0;
        } else if (bmi >= 24 && bmi <= 27.9) {
            bmiScore = 70.0;
        } else if (bmi >= 28) {
            bmiScore = 40.0;
        } else {
            bmiScore = 60.0;
        }

        // 计算体脂率得分（通用标准）
        double bodyFatScore;
        if (bodyFatPercentage >= 15 && bodyFatPercentage <= 25) {
            bodyFatScore = 100.0;
        } else if (bodyFatPercentage > 25 && bodyFatPercentage <= 30) {
            bodyFatScore = 70.0;
        } else if (bodyFatPercentage > 30) {
            bodyFatScore = 40.0;
        } else {
            bodyFatScore = 60.0;
        }

        // 加权计算总分
        return bmiScore * bmiWeight + bodyFatScore * bodyFatWeight;
    }

}
