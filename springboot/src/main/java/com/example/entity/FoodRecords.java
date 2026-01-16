package com.example.entity;

public class FoodRecords {

    /**记录ID */
    private Integer id;
    /**用户ID */
    private Integer userId;
    /**食物名称 */
    private String foodName;
    /**餐次类型（1=早餐，2=午餐，3=晚餐，4=加餐） */
    private Integer mealType;
    /**食物图片URL */
    private String imageUrl;

    /**记录日期 */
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

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public Integer getMealType() {
        return mealType;
    }

    public void setMealType(Integer mealType) {
        this.mealType = mealType;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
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
