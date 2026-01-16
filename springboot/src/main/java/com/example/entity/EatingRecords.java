package com.example.entity;

public class EatingRecords {

    /**ID */
    private Integer id;
    /**用户 */
    private Integer userId;
    /**食物名称 */
    private String foodsName;
    /**热量（千卡） */
    private double calorie;
    /**蛋白质（克） */
    private double protein;
    /**脂肪（克） */
    private double fat;
    /**碳水化合物（克） */
    private double carbohydrate;
    /**维生素A国际单位（IU） */
    private Integer vitaminA;
    /**维生素B1（毫克） */
    private double vitaminB1;
    /**维生素B2（毫克） */
    private double vitaminB2;
    /**烟酸（毫克） */
    private double niacin;
    /**维生素C（毫克） */
    private double vitaminC;
    /**钙（毫克） */
    private double calcium;
    /**铁（毫克） */
    private double iron;
    /**记录日期 */
    private String date;
    /**用户名*/
    private String userName;

    // Getters and Setters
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

    public String getFoodsName() {
        return foodsName;
    }

    public void setFoodsName(String foodsName) {
        this.foodsName = foodsName;
    }

    public double getCalorie() {
        return calorie;
    }

    public void setCalorie(double calorie) {
        this.calorie = calorie;
    }

    public double getProtein() {
        return protein;
    }

    public void setProtein(double protein) {
        this.protein = protein;
    }

    public double getFat() {
        return fat;
    }

    public void setFat(double fat) {
        this.fat = fat;
    }

    public double getCarbohydrate() {
        return carbohydrate;
    }

    public void setCarbohydrate(double carbohydrate) {
        this.carbohydrate = carbohydrate;
    }

    public Integer getVitaminA() {
        return vitaminA;
    }

    public void setVitaminA(Integer vitaminA) {
        this.vitaminA = vitaminA;
    }

    public double getVitaminB1() {
        return vitaminB1;
    }

    public void setVitaminB1(double vitaminB1) {
        this.vitaminB1 = vitaminB1;
    }

    public double getVitaminB2() {
        return vitaminB2;
    }

    public void setVitaminB2(double vitaminB2) {
        this.vitaminB2 = vitaminB2;
    }

    public double getNiacin() {
        return niacin;
    }

    public void setNiacin(double niacin) {
        this.niacin = niacin;
    }

    public double getVitaminC() {
        return vitaminC;
    }

    public void setVitaminC(double vitaminC) {
        this.vitaminC = vitaminC;
    }

    public double getCalcium() {
        return calcium;
    }

    public void setCalcium(double calcium) {
        this.calcium = calcium;
    }

    public double getIron() {
        return iron;
    }

    public void setIron(double iron) {
        this.iron = iron;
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