package com.club.entity;

import java.util.Date;

/** 社团实体 */
public class Club {
    private Integer id;
    private String name;
    private String description;
    private Integer leaderUserId;
    private Integer publishApproved;  // 0 未审核 1 已通过
    private Integer status;           // 0 停用 1 正常
    private Date createTime;
    // 关联展示字段
    private String leaderName;
    private Integer memberCount;

    public Club() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getLeaderUserId() { return leaderUserId; }
    public void setLeaderUserId(Integer leaderUserId) { this.leaderUserId = leaderUserId; }
    public Integer getPublishApproved() { return publishApproved; }
    public void setPublishApproved(Integer publishApproved) { this.publishApproved = publishApproved; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public String getLeaderName() { return leaderName; }
    public void setLeaderName(String leaderName) { this.leaderName = leaderName; }
    public Integer getMemberCount() { return memberCount; }
    public void setMemberCount(Integer memberCount) { this.memberCount = memberCount; }

    public String getApproveName() {
        return publishApproved != null && publishApproved == 1 ? "已通过" : "未审核";
    }
}
