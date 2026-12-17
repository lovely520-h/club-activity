package com.club.entity;

import java.util.Date;

/** 操作日志实体 */
public class AuditLog {
    private Integer id;
    private Integer operatorId;
    private String operator;
    private String action;
    private Date createTime;

    public AuditLog() {}
    public AuditLog(String operator, String action) {
        this.operator = operator;
        this.action = action;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getOperatorId() { return operatorId; }
    public void setOperatorId(Integer operatorId) { this.operatorId = operatorId; }
    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}
