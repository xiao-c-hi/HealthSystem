package com.example.entity;

import java.util.List;

public class Comment {

    /**ID */
    private Integer id;
    /**内容 */
    private String content;
    /**用户ID */
    private Integer userId;
    /**时间 */
    private String time;
    /**父级ID */
    private Integer pid;
    /**关联模块ID */
    private Integer fid;
    /**根节点ID */
    private Integer rootId;
    /**用户名*/
    private  String userName;
    /**帖子名*/
    private  String forumTitle;
    /**头像*/
    private  String UserAvatar;

    private  List<Comment> children;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Integer getPid() {
        return pid;
    }

    public void setPid(Integer pid) {
        this.pid = pid;
    }

    public Integer getFid() {
        return fid;
    }

    public void setFid(Integer fid) {
        this.fid = fid;
    }

    public Integer getRootId() {
        return rootId;
    }

    public void setRootId(Integer rootId) {
        this.rootId = rootId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getForumTitle() {
        return forumTitle;
    }

    public void setForumTitle(String forumTitle) {
        this.forumTitle = forumTitle;
    }

    public void setChildren(List<Comment> children) {
        this.children=children;
    }

    public List<Comment> getChildren() {
        return children;
    }

    public String getUserAvatar() {
        return UserAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        UserAvatar = userAvatar;
    }
}
