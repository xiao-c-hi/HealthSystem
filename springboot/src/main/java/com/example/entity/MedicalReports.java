package com.example.entity;

import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class MedicalReports {

    /**ID */
    private Integer id;
    /**用户ID */
    private Integer userId;
    /**文件名 */
    private String fileName;
    /**文件存储路径 */
    private String filePath;
    /**上传日期 */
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

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
