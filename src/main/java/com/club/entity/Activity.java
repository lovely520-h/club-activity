package com.club.entity;

import java.util.Date;

/** 活动实体 */
public class Activity {
    private Integer id;
    private Integer clubId;
    private Integer publisherId;
    private String title;
    private String description;
    private String location;
    private Date startTime;
    private Date endTime;
    private Integer capacity;
    private Date regDeadline;
    private String checkinCode;
    private String regStatus;   // OPEN / CLOSED
    private String status;      // PUBLISHED / ONGOING / ENDED / ARCHIVED
    private Date createTime;
    // 关联展示字段
    private String clubName;
    private String publisherName;
    private Integer signupCount;   // 已报名人数
    private Integer checkedCount;  // 已签到人数
    private String applyStatus;    // 当前登录学生的报名状态（视图用）

    public Activity() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getClubId() { return clubId; }
    public void setClubId(Integer clubId) { this.clubId = clubId; }
    public Integer getPublisherId() { return publisherId; }
    public void setPublisherId(Integer publisherId) { this.publisherId = publisherId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Date getStartTime() { return startTime; }
    public void setStartTime(Date startTime) { this.startTime = startTime; }
    public Date getEndTime() { return endTime; }
    public void setEndTime(Date endTime) { this.endTime = endTime; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Date getRegDeadline() { return regDeadline; }
    public void setRegDeadline(Date regDeadline) { this.regDeadline = regDeadline; }
    public String getCheckinCode() { return checkinCode; }
    public void setCheckinCode(String checkinCode) { this.checkinCode = checkinCode; }
    public String getRegStatus() { return regStatus; }
    public void setRegStatus(String regStatus) { this.regStatus = regStatus; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }
    public String getPublisherName() { return publisherName; }
    public void setPublisherName(String publisherName) { this.publisherName = publisherName; }
    public Integer getSignupCount() { return signupCount; }
    public void setSignupCount(Integer signupCount) { this.signupCount = signupCount; }
    public Integer getCheckedCount() { return checkedCount; }
    public void setCheckedCount(Integer checkedCount) { this.checkedCount = checkedCount; }
    public String getApplyStatus() { return applyStatus; }
    public void setApplyStatus(String applyStatus) { this.applyStatus = applyStatus; }

    public String getStatusName() {
        if ("PUBLISHED".equals(status)) return "报名中";
        if ("ONGOING".equals(status)) return "签到中";
        if ("ENDED".equals(status)) return "已结束";
        if ("ARCHIVED".equals(status)) return "已归档";
        return "草稿";
    }

    public String getRegStatusName() {
        return "OPEN".equals(regStatus) ? "开放报名" : "报名已关闭";
    }
}
