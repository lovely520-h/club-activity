-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: club_activity
-- ------------------------------------------------------
-- Server version	8.0.44

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `club_activity`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `club_activity` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `club_activity`;

--
-- Table structure for table `activity`
--

DROP TABLE IF EXISTS `activity`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `activity` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '活动ID',
  `club_id` int NOT NULL COMMENT '发布社团ID',
  `publisher_id` int NOT NULL COMMENT '发布人ID',
  `title` varchar(200) NOT NULL COMMENT '活动名称',
  `description` text COMMENT '活动简介',
  `location` varchar(200) NOT NULL COMMENT '活动地点',
  `start_time` datetime NOT NULL COMMENT '活动时间',
  `end_time` datetime NOT NULL COMMENT '结束时间',
  `capacity` int NOT NULL COMMENT '名额上限',
  `reg_deadline` datetime NOT NULL COMMENT '报名截止时间',
  `checkin_code` varchar(20) NOT NULL COMMENT '签到码',
  `reg_status` varchar(20) NOT NULL DEFAULT 'OPEN' COMMENT '报名状态 OPEN/CLOSED',
  `status` varchar(20) NOT NULL DEFAULT 'PUBLISHED' COMMENT '活动状态',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='活动表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `activity`
--

LOCK TABLES `activity` WRITE;
/*!40000 ALTER TABLE `activity` DISABLE KEYS */;
INSERT INTO `activity` VALUES (1,1,2,'Java Web 技术分享会','从 Servlet 到 JSP，带你入门 Java Web 开发','第三教学楼 301','2026-12-25 14:00:00','2026-12-25 16:00:00',3,'2026-12-24 18:00:00','JAVA2026','OPEN','PUBLISHED','2026-12-17 13:42:18'),(2,1,2,'校园摄影展','优秀摄影作品线下展览与评选','图书馆一楼大厅','2026-12-20 09:00:00','2026-12-20 17:00:00',50,'2026-12-19 18:00:00','PHOTO2026','OPEN','ONGOING','2026-12-17 13:42:18'),(3,2,3,'新人破冰团建','摄影社新成员见面与交流活动','大学生活动中心','2026-12-10 15:00:00','2026-12-10 17:00:00',30,'2026-12-09 18:00:00','TEAM1026','CLOSED','ENDED','2026-12-17 13:42:18'),(4,1,2,'算法竞赛经验谈','邀请学长分享 ACM 竞赛经验','第二教学楼 205','2026-11-28 19:00:00','2026-11-28 21:00:00',100,'2026-11-27 18:00:00','ALG1128','CLOSED','ARCHIVED','2026-12-17 13:42:18');
/*!40000 ALTER TABLE `activity` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `audit_log`
--

DROP TABLE IF EXISTS `audit_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `audit_log` (
  `id` int NOT NULL AUTO_INCREMENT,
  `operator_id` int DEFAULT NULL COMMENT '操作人ID',
  `operator` varchar(50) DEFAULT NULL COMMENT '操作人账号',
  `action` varchar(200) NOT NULL COMMENT '操作描述',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='操作日志表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `audit_log`
--

LOCK TABLES `audit_log` WRITE;
/*!40000 ALTER TABLE `audit_log` DISABLE KEYS */;
INSERT INTO `audit_log` VALUES (1,1,'admin','系统初始化完成','2026-12-17 13:42:18');
/*!40000 ALTER TABLE `audit_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `club`
--

DROP TABLE IF EXISTS `club`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `club` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '社团ID',
  `name` varchar(100) NOT NULL COMMENT '社团名称',
  `description` varchar(500) DEFAULT NULL COMMENT '社团简介',
  `leader_user_id` int DEFAULT NULL COMMENT '负责人用户ID',
  `publish_approved` tinyint NOT NULL DEFAULT '0' COMMENT '发布权限审核 0未通过 1通过',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态 0停用 1正常',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='社团表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `club`
--

LOCK TABLES `club` WRITE;
/*!40000 ALTER TABLE `club` DISABLE KEYS */;
INSERT INTO `club` VALUES (1,'计算机协会','专注编程与算法交流，定期举办技术分享会',2,1,1,'2026-12-17 13:42:18'),(2,'摄影社','用镜头记录生活，分享摄影技巧',3,0,1,'2026-12-17 13:42:18');
/*!40000 ALTER TABLE `club` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `registration`
--

DROP TABLE IF EXISTS `registration`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `registration` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '报名ID',
  `activity_id` int NOT NULL COMMENT '活动ID',
  `user_id` int NOT NULL COMMENT '学生ID',
  `register_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '报名时间',
  `sign_status` varchar(20) NOT NULL DEFAULT 'REGISTERED' COMMENT '签到状态',
  `checkin_type` varchar(20) DEFAULT NULL COMMENT '签到方式',
  `checkin_time` datetime DEFAULT NULL COMMENT '签到时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_act_user` (`activity_id`,`user_id`),
  KEY `idx_activity` (`activity_id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='报名签到表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `registration`
--

LOCK TABLES `registration` WRITE;
/*!40000 ALTER TABLE `registration` DISABLE KEYS */;
INSERT INTO `registration` VALUES (1,1,10,'2026-12-18 10:00:00','REGISTERED',NULL,NULL),(2,1,11,'2026-12-18 11:00:00','REGISTERED',NULL,NULL),(3,2,10,'2026-12-15 10:00:00','CHECKED_IN','CODE','2026-12-20 09:10:00'),(4,2,11,'2026-12-15 11:00:00','CHECKED_IN','FORM','2026-12-20 09:25:00'),(5,2,12,'2026-12-16 10:00:00','ABSENT',NULL,NULL),(6,3,13,'2026-12-05 10:00:00','CHECKED_IN','CODE','2026-12-10 15:05:00'),(7,4,10,'2026-11-20 10:00:00','CHECKED_IN','FORM','2026-11-28 19:02:00');
/*!40000 ALTER TABLE `registration` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sys_user`
--

DROP TABLE IF EXISTS `sys_user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_user` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(50) NOT NULL COMMENT '登录账号',
  `password` varchar(100) NOT NULL COMMENT '密码(明文,教学演示)',
  `real_name` varchar(50) NOT NULL COMMENT '真实姓名',
  `role` varchar(20) NOT NULL DEFAULT 'STUDENT' COMMENT '角色',
  `student_no` varchar(30) DEFAULT NULL COMMENT '学号',
  `phone` varchar(30) DEFAULT NULL COMMENT '手机号',
  `club_id` int DEFAULT NULL COMMENT '所属社团ID(负责人)',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态 0禁用 1正常',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_user`
--

LOCK TABLES `sys_user` WRITE;
/*!40000 ALTER TABLE `sys_user` DISABLE KEYS */;
INSERT INTO `sys_user` VALUES (1,'admin','123456','系统管理员','ADMIN',NULL,'13800000000',NULL,1,'2026-12-17 13:42:18'),(2,'leader1','123456','张明','LEADER','T2021001','13900000001',1,1,'2026-12-17 13:42:18'),(3,'leader2','123456','李红','LEADER','T2021002','13900000002',2,1,'2026-12-17 13:42:18'),(10,'stu1','123456','王强','STUDENT','20210101','13700000001',NULL,1,'2026-12-17 13:42:18'),(11,'stu2','123456','刘洋','STUDENT','20210102','13700000002',NULL,1,'2026-12-17 13:42:18'),(12,'stu3','123456','陈静','STUDENT','20210103','13700000003',NULL,1,'2026-12-17 13:42:18'),(13,'stu4','123456','赵磊','STUDENT','20210104','13700000004',NULL,1,'2026-12-17 13:42:18');
/*!40000 ALTER TABLE `sys_user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-17 13:55:36
