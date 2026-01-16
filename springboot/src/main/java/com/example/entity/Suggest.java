package com.example.entity;

public class Suggest {

    /**ID */
    private Integer id;
    /**餐次类型（1=早餐，2=午餐，3=晚餐，4=加餐） */
    private Integer mealType;
    /**标题 */
    private String title;
    /**简介 */
    private String description;
    /**封面 */
    private String img;
    /**内容 */
    private String content;
    /**用户ID */
    private Integer userId;
    /**发帖时间 */
    private String time;
    /**浏览量 */
    private Integer readCount;
    /**用户名 */
    private  String UserName;
    /**头像*/
    private  String UserAvatar;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getMealType() {
        return mealType;
    }

    public void setMealType(Integer mealType) {
        this.mealType = mealType;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public Integer getReadCount() {
        return readCount;
    }

    public void setReadCount(Integer readCount) {
        this.readCount = readCount;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }

    public String getUserAvatar() {
        return UserAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        UserAvatar = userAvatar;
    }
}
