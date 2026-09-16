DROP TABLE IF EXISTS `absent`;
DROP TABLE IF EXISTS `moveout`;
DROP TABLE IF EXISTS `student`;
DROP TABLE IF EXISTS `dormitory`;
DROP TABLE IF EXISTS `building`;
DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(200) NOT NULL,
  `name` varchar(50) DEFAULT NULL,
  `gender` varchar(10) DEFAULT NULL,
  `telephone` varchar(20) DEFAULT NULL,
  `flag` int NOT NULL DEFAULT '0',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `building` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL,
  `introduction` varchar(1000) DEFAULT NULL,
  `admin_id` int DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_admin_id` (`admin_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `dormitory` (
  `id` int NOT NULL AUTO_INCREMENT,
  `building_id` int NOT NULL,
  `name` varchar(50) NOT NULL,
  `type` int DEFAULT NULL,
  `available` int DEFAULT '0',
  `telephone` varchar(20) DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_building_id` (`building_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `student` (
  `id` int NOT NULL AUTO_INCREMENT,
  `number` varchar(50) NOT NULL,
  `name` varchar(50) NOT NULL,
  `gender` varchar(10) DEFAULT NULL,
  `dormitory_id` int DEFAULT NULL,
  `state` varchar(20) DEFAULT '入住',
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_number` (`number`),
  KEY `idx_dormitory_id` (`dormitory_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `absent` (
  `id` int NOT NULL AUTO_INCREMENT,
  `building_id` int DEFAULT NULL,
  `dormitory_id` int DEFAULT NULL,
  `student_id` int DEFAULT NULL,
  `dormitory_admin_id` int DEFAULT NULL,
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP,
  `reason` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_student_id` (`student_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `moveout` (
  `id` int NOT NULL AUTO_INCREMENT,
  `student_id` int DEFAULT NULL,
  `dormitory_id` int DEFAULT NULL,
  `reason` varchar(500) DEFAULT NULL,
  `create_date` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `user` VALUES (1,'songyu','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5Eh','宋玉','女','13312345678',0,'2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `user` VALUES (2,'wwl','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5Eh','王力','男','13612345678',0,'2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `user` VALUES (16,'zzl','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5Eh','张三','女','13312345678',0,'2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `user` VALUES (19,'admin','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5Eh','王五','男','13312345678',1,'2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `user` VALUES (29,'xiaowang','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5Eh','王二','女','13511111188',0,'2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `user` VALUES (43,'xiaoliu','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5Eh','小六','男','13511111111',1,'2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `user` VALUES (44,'admin22','$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5Eh','管理员','男','13522222222',1,'2025-05-01 08:00:00','2025-05-01 08:00:00');

INSERT INTO `building` VALUES (1,'1号楼','计算机学院宿舍一号楼',16,'2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `building` VALUES (2,'2号楼','计算机学院宿舍二号楼',16,'2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `building` VALUES (17,'6号楼','大数据宿舍一号楼',2,'2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `building` VALUES (24,'12号楼','大数据专业专用宿舍楼',16,'2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `building` VALUES (25,'5号宿舍楼','新建的豪华宿舍楼，单人单间',16,'2025-05-01 08:00:00','2025-05-01 08:00:00');

INSERT INTO `dormitory` VALUES (1,1,'101',4,0,'88230001','2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `dormitory` VALUES (2,21,'1102',2,2,'13811111111','2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `dormitory` VALUES (3,1,'211',4,0,'88230007','2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `dormitory` VALUES (4,2,'212',6,1,'88230008','2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `dormitory` VALUES (5,2,'321',8,6,'88230013','2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `dormitory` VALUES (6,2,'322',10,10,'88230016','2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `dormitory` VALUES (39,19,'1001',5,3,'01118881','2025-05-01 08:00:00','2025-05-01 08:00:00');
INSERT INTO `dormitory` VALUES (42,17,'888',2,2,'13688888888','2025-05-01 08:00:00','2025-05-01 08:00:00');

INSERT INTO `student` VALUES (1,'2025006','王伟','女',3,'入住','2025-09-29 13:34:35','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (2,'002','曹海','男',1,'迁出','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (3,'003','李力','男',1,'迁出','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (4,'004','赵昭','男',39,'迁出','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (5,'005','王维利','男',2,'迁出','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (6,'006','李双','女',2,'入住','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (8,'008','孙奇','男',2,'入住','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (9,'009','李立','女',3,'入住','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (11,'011','赵正义','男',3,'入住','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (12,'012','李明','男',3,'入住','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (13,'013','许鹏飞','男',4,'入住','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (14,'014','朱海','男',4,'入住','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (15,'015','苏苏苏','男',4,'入住','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (16,'016','李雪','女',4,'入住','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (17,'017','李爽','女',4,'入住','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (18,'018','王纯','女',4,'迁出','2022-04-14 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (63,'019','小明','男',5,'迁出','2022-04-17 00:00:00','2025-05-01 08:00:00');
INSERT INTO `student` VALUES (76,'2025007','张三','男',5,'入住','2025-09-29 13:28:38','2025-05-01 08:00:00');

INSERT INTO `absent` VALUES (13,1,2,5,16,'2025-09-30 16:30:08','身体不舒服，回家修养了');
INSERT INTO `absent` VALUES (15,2,5,76,33,'2025-10-10 14:11:10','出去玩了，暂时回不去');
INSERT INTO `absent` VALUES (20,1,1,2,16,'2025-09-30 15:24:28','找同学玩去了，规定时间没回宿舍');
INSERT INTO `absent` VALUES (21,2,4,17,29,'2025-09-30 15:26:13','家里有事儿，回老家了');
INSERT INTO `absent` VALUES (24,2,4,13,2,'2025-10-10 14:05:40','家里有事儿，回老家了');
INSERT INTO `absent` VALUES (25,1,3,1,2,'2025-12-23 21:25:32','出去约会了');
INSERT INTO `absent` VALUES (26,1,1,2,16,'2025-12-30 00:00:00','其他原因');

INSERT INTO `moveout` VALUES (4,4,39,'毕业了，啦啦啦','2025-10-09 13:36:39');
INSERT INTO `moveout` VALUES (5,5,2,'已经毕业了','2022-04-14 00:00:00');
INSERT INTO `moveout` VALUES (15,63,6,'休学一段时间，暂时离开学校，不在住宿','2025-09-28 16:15:25');
INSERT INTO `moveout` VALUES (17,18,4,'毕业','2022-04-27 00:00:00');
INSERT INTO `moveout` VALUES (24,2,1,'已毕业','2025-09-26 00:00:00');
INSERT INTO `moveout` VALUES (26,3,1,'已成功毕业，不需要再住校了','2025-09-27 14:00:00');
