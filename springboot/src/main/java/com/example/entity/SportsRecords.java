package com.example.entity;

public class SportsRecords {

    /**ID */
    private Integer id;
    /**用户ID */
    private Integer userId;
    /**运动类型 */
    private String type;
    /**运动时长 */
    private Integer during;
    /**运动距离 */
    private Double distance;
    /**卡路里 */
    private Double calorie;
    /**记录日期 */
    private String date;
    /**用户名*/
    private  String userName;
    // 添加统计字段
    private Integer totalDuring;
    private Double totalDistance;
    private Double totalCalorie;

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getDuring() {
        return during;
    }

    public void setDuring(Integer during) {
        this.during = during;
    }

    public Double getDistance() {
        return distance;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }

    public Double getCalorie() {
        return calorie;
    }

    public void setCalorie(Double calorie) {
        this.calorie = calorie;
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

    public Integer getTotalDuring() {
        return totalDuring;
    }

    public void setTotalDuring(Integer totalDuring) {
        this.totalDuring = totalDuring;
    }

    public Double getTotalDistance() {
        return totalDistance;
    }

    public void setTotalDistance(Double totalDistance) {
        this.totalDistance = totalDistance;
    }

    public Double getTotalCalorie() {
        return totalCalorie;
    }

    public void setTotalCalorie(Double totalCalorie) {
        this.totalCalorie = totalCalorie;
    }
}

