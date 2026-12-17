-- =============================================================
-- 社团活动报名与签到管理系统 数据库脚本
-- MySQL 8.0 / 字符集 utf8mb4
-- =============================================================

CREATE DATABASE IF NOT EXISTS `club_activity` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `club_activity`;

-- ----------------------------
-- 1. 用户表  sys_user
-- role: ADMIN=管理员 / LEADER=社团负责人 / STUDENT=普通学生
-- status: 0=禁用 1=正常
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
  `id`           INT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
  `username`     VARCHAR(50)  NOT NULL COMMENT '登录账号',
  `password`     VARCHAR(100) NOT NULL COMMENT '密码(明文,教学演示)',
  `real_name`    VARCHAR(50)  NOT NULL COMMENT '真实姓名',
  `role`         VARCHAR(20)  NOT NULL DEFAULT 'STUDENT' COMMENT '角色',
  `student_no`   VARCHAR(30)  DEFAULT NULL COMMENT '学号',
  `phone`        VARCHAR(30)  DEFAULT NULL COMMENT '手机号',
  `club_id`      INT          DEFAULT NULL COMMENT '所属社团ID(负责人)',
  `status`       TINYINT      NOT NULL DEFAULT 1 COMMENT '状态 0禁用 1正常',
  `create_time`  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ----------------------------
-- 2. 社团表  club
-- publish_approved: 0=未审核发布权限 1=已通过
-- ----------------------------
DROP TABLE IF EXISTS `club`;
CREATE TABLE `club` (
  `id`               INT AUTO_INCREMENT PRIMARY KEY COMMENT '社团ID',
  `name`             VARCHAR(100) NOT NULL COMMENT '社团名称',
  `description`      VARCHAR(500) DEFAULT NULL COMMENT '社团简介',
  `leader_user_id`   INT          DEFAULT NULL COMMENT '负责人用户ID',
  `publish_approved` TINYINT      NOT NULL DEFAULT 0 COMMENT '发布权限审核 0未通过 1通过',
  `status`           TINYINT      NOT NULL DEFAULT 1 COMMENT '状态 0停用 1正常',
  `create_time`      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='社团表';

-- ----------------------------
-- 3. 活动表  activity
-- status: DRAFT草稿 / PUBLISHED报名中 / ONGOING签到中 / ENDED已结束待归档 / ARCHIVED已归档
-- reg_status: OPEN报名中 / CLOSED已关闭(名额满/截止)
-- ----------------------------
DROP TABLE IF EXISTS `activity`;
CREATE TABLE `activity` (
  `id`           INT AUTO_INCREMENT PRIMARY KEY COMMENT '活动ID',
  `club_id`      INT          NOT NULL COMMENT '发布社团ID',
  `publisher_id` INT          NOT NULL COMMENT '发布人ID',
  `title`        VARCHAR(200) NOT NULL COMMENT '活动名称',
  `description`  TEXT         DEFAULT NULL COMMENT '活动简介',
  `location`     VARCHAR(200) NOT NULL COMMENT '活动地点',
  `start_time`   DATETIME     NOT NULL COMMENT '活动时间',
  `end_time`     DATETIME     NOT NULL COMMENT '结束时间',
  `capacity`     INT          NOT NULL COMMENT '名额上限',
  `reg_deadline` DATETIME     NOT NULL COMMENT '报名截止时间',
  `checkin_code` VARCHAR(20)  NOT NULL COMMENT '签到码',
  `reg_status`   VARCHAR(20)  NOT NULL DEFAULT 'OPEN' COMMENT '报名状态 OPEN/CLOSED',
  `status`       VARCHAR(20)  NOT NULL DEFAULT 'PUBLISHED' COMMENT '活动状态',
  `create_time`  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='活动表';

-- ----------------------------
-- 4. 报名签到表  registration
-- sign_status: REGISTERED已报名 / CHECKED_IN已签到 / ABSENT缺席
-- checkin_type: CODE签到码 / FORM表单
-- 唯一约束: 一人不能重复报名同一活动
-- ----------------------------
DROP TABLE IF EXISTS `registration`;
CREATE TABLE `registration` (
  `id`          INT AUTO_INCREMENT PRIMARY KEY COMMENT '报名ID',
  `activity_id` INT          NOT NULL COMMENT '活动ID',
  `user_id`     INT          NOT NULL COMMENT '学生ID',
  `register_time` DATETIME   NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '报名时间',
  `sign_status` VARCHAR(20)  NOT NULL DEFAULT 'REGISTERED' COMMENT '签到状态',
  `checkin_type` VARCHAR(20) DEFAULT NULL COMMENT '签到方式',
  `checkin_time` DATETIME    DEFAULT NULL COMMENT '签到时间',
  UNIQUE KEY `uk_act_user` (`activity_id`, `user_id`),
  KEY `idx_activity` (`activity_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='报名签到表';

-- ----------------------------
-- 5. 操作日志表  audit_log
-- ----------------------------
DROP TABLE IF EXISTS `audit_log`;
CREATE TABLE `audit_log` (
  `id`          INT AUTO_INCREMENT PRIMARY KEY,
  `operator_id` INT          DEFAULT NULL COMMENT '操作人ID',
  `operator`    VARCHAR(50)  DEFAULT NULL COMMENT '操作人账号',
  `action`      VARCHAR(200) NOT NULL COMMENT '操作描述',
  `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表';

-- =============================================================
-- 初始数据
-- =============================================================

-- 管理员账号: admin / 123456
-- 负责人账号: leader1 / 123456 , leader2 / 123456
-- 学生账号:   stu1 / 123456 ... stu4 / 123456
INSERT INTO `sys_user` (`id`,`username`,`password`,`real_name`,`role`,`student_no`,`phone`,`club_id`,`status`) VALUES
(1,'admin','123456','系统管理员','ADMIN',NULL,'13800000000',NULL,1),
(2,'leader1','123456','张明','LEADER','T2021001','13900000001',1,1),
(3,'leader2','123456','李红','LEADER','T2021002','13900000002',2,1),
(10,'stu1','123456','王强','STUDENT','20210101','13700000001',NULL,1),
(11,'stu2','123456','刘洋','STUDENT','20210102','13700000002',NULL,1),
(12,'stu3','123456','陈静','STUDENT','20210103','13700000003',NULL,1),
(13,'stu4','123456','赵磊','STUDENT','20210104','13700000004',NULL,1);

INSERT INTO `club` (`id`,`name`,`description`,`leader_user_id`,`publish_approved`,`status`) VALUES
(1,'计算机协会','专注编程与算法交流，定期举办技术分享会',2,1,1),
(2,'摄影社','用镜头记录生活，分享摄影技巧',3,0,1);

-- 活动: 1=报名中, 2=签到中, 3=已结束待归档, 4=已归档
INSERT INTO `activity` (`id`,`club_id`,`publisher_id`,`title`,`description`,`location`,`start_time`,`end_time`,`capacity`,`reg_deadline`,`checkin_code`,`reg_status`,`status`) VALUES
(1,1,2,'Java Web 技术分享会','从 Servlet 到 JSP，带你入门 Java Web 开发','第三教学楼 301','2026-12-25 14:00:00','2026-12-25 16:00:00',3,'2026-12-24 18:00:00','JAVA2026','OPEN','PUBLISHED'),
(2,1,2,'校园摄影展','优秀摄影作品线下展览与评选','图书馆一楼大厅','2026-12-20 09:00:00','2026-12-20 17:00:00',50,'2026-12-19 18:00:00','PHOTO2026','OPEN','ONGOING'),
(3,2,3,'新人破冰团建','摄影社新成员见面与交流活动','大学生活动中心','2026-12-10 15:00:00','2026-12-10 17:00:00',30,'2026-12-09 18:00:00','TEAM1026','CLOSED','ENDED'),
(4,1,2,'算法竞赛经验谈','邀请学长分享 ACM 竞赛经验','第二教学楼 205','2026-11-28 19:00:00','2026-11-28 21:00:00',100,'2026-11-27 18:00:00','ALG1128','CLOSED','ARCHIVED');

-- 报名数据: 活动1 已有2人(还剩1个名额), 活动2 有各种签到状态, 活动3/4 历史数据
INSERT INTO `registration` (`id`,`activity_id`,`user_id`,`register_time`,`sign_status`,`checkin_type`,`checkin_time`) VALUES
(1,1,10,'2026-12-18 10:00:00','REGISTERED',NULL,NULL),
(2,1,11,'2026-12-18 11:00:00','REGISTERED',NULL,NULL),
(3,2,10,'2026-12-15 10:00:00','CHECKED_IN','CODE','2026-12-20 09:10:00'),
(4,2,11,'2026-12-15 11:00:00','CHECKED_IN','FORM','2026-12-20 09:25:00'),
(5,2,12,'2026-12-16 10:00:00','ABSENT',NULL,NULL),
(6,3,13,'2026-12-05 10:00:00','CHECKED_IN','CODE','2026-12-10 15:05:00'),
(7,4,10,'2026-11-20 10:00:00','CHECKED_IN','FORM','2026-11-28 19:02:00');

INSERT INTO `audit_log` (`operator_id`,`operator`,`action`,`create_time`) VALUES
(1,'admin','系统初始化完成',NOW());

-- 校验
SELECT '用户数' AS item, COUNT(*) AS cnt FROM sys_user
UNION ALL SELECT '社团数', COUNT(*) FROM club
UNION ALL SELECT '活动数', COUNT(*) FROM activity
UNION ALL SELECT '报名数', COUNT(*) FROM registration;
