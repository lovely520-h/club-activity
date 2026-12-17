package com.club.entity;

import java.util.Date;

/** 报名/签到记录实体 */
public class Registration {
    private Integer id;
    private Integer activityId;
    private Integer userId;
    private Date registerTime;
    private String signStatus;   // REGISTERED / CHECKED_IN / ABSENT
    private String checkinType;  // CODE / FORM
    private Date checkinTime;
    // 关联展示字段
    private String realName;
    private String studentNo;
    private String phone;
    private String title;
    private String username;

    public Registration() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getActivityId() { return activityId; }
    public void setActivityId(Integer activityId) { this.activityId = activityId; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Date getRegisterTime() { return registerTime; }
    public void setRegisterTime(Date registerTime) { this.registerTime = registerTime; }
    public String getSignStatus() { return signStatus; }
    public void setSignStatus(String signStatus) { this.signStatus = signStatus; }
    public String getCheckinType() { return checkinType; }
    public void setCheckinType(String checkinType) { this.checkinType = checkinType; }
    public Date getCheckinTime() { return checkinTime; }
    public void setCheckinTime(Date checkinTime) { this.checkinTime = checkinTime; }
    public String getRealName() { return realName; }
    public void setRealName(String realName) { this.realName = realName; }
    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getSignStatusName() {
        if ("CHECKED_IN".equals(signStatus)) return "已签到";
        if ("ABSENT".equals(signStatus)) return "缺席";
        return "已报名";
    }

    public String getCheckinTypeName() {
        if ("CODE".equals(checkinType)) return "签到码";
        if ("FORM".equals(checkinType)) return "表单";
        return "";
    }
}
