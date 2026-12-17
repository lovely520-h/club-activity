package com.club.entity;

import java.util.Date;

/** 用户实体：管理员 / 社团负责人 / 普通学生 */
public class User {
    private Integer id;
    private String username;
    private String password;
    private String realName;
    private String role;       // ADMIN / LEADER / STUDENT
    private String studentNo;
    private String phone;
    private Integer clubId;
    private Integer status;    // 0 禁用 1 正常
    private Date createTime;
    // 关联展示字段
    private String clubName;

    public User() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRealName() { return realName; }
    public void setRealName(String realName) { this.realName = realName; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Integer getClubId() { return clubId; }
    public void setClubId(Integer clubId) { this.clubId = clubId; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }

    /** 角色中文名，便于 JSP 展示 */
    public String getRoleName() {
        if ("ADMIN".equals(role)) return "管理员";
        if ("LEADER".equals(role)) return "社团负责人";
        return "普通学生";
    }
}
