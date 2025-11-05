-- MySQL dump 10.13  Distrib 8.0.28, for Win64 (x86_64)
--
-- Host: localhost    Database: testhrms
-- ------------------------------------------------------
-- Server version	8.0.28

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `leave_request`
--

DROP TABLE IF EXISTS `leave_request`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `leave_request` (
  `partial_day_hours` int NOT NULL,
  `account_id` bigint DEFAULT NULL,
  `approved_user_id` bigint DEFAULT NULL,
  `created_on` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `total_days` bigint NOT NULL,
  `updated_on` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `comment_byhr` varchar(255) DEFAULT NULL,
  `end_date` varchar(255) DEFAULT NULL,
  `leave_title` varchar(255) DEFAULT NULL,
  `leave_type` varchar(255) DEFAULT NULL,
  `reason_for_leave` varchar(255) DEFAULT NULL,
  `start_date` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT 'Pending',
  PRIMARY KEY (`id`),
  KEY `FKhbm0djbfrihp5mhp4wx2f9erc` (`account_id`),
  CONSTRAINT `FKhbm0djbfrihp5mhp4wx2f9erc` FOREIGN KEY (`account_id`) REFERENCES `account` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `leave_request`
--

LOCK TABLES `leave_request` WRITE;
/*!40000 ALTER TABLE `leave_request` DISABLE KEYS */;
INSERT INTO `leave_request` (`partial_day_hours`, `account_id`, `approved_user_id`, `created_on`, `id`, `total_days`, `updated_on`, `comment_byhr`, `end_date`, `leave_title`, `leave_type`, `reason_for_leave`, `start_date`, `status`) VALUES (0,1,17,'2023-07-07 18:59:00',1,1,'2023-07-07 19:04:09','This is approved.','10-07-2023','Medical Appointment','Sick Leave','Back Pain','10-07-2023','Approved'),(0,2,17,'2023-07-07 20:22:06',2,3,'2023-07-07 20:26:45',NULL,'17-07-2023','Pinic ','Compensatory Leave','I have my family pinic next week.','13-07-2023','Rejected'),(0,17,17,'2023-07-07 21:18:16',3,1,'2023-07-07 21:20:26',NULL,'20-07-2023','Wedding Ceremony','Unpaid Leave','I need to attend my sister\'s weeding in upcoming Thursday.','20-07-2023','Rejected'),(0,17,17,'2023-07-07 21:18:16',4,1,'2023-07-07 21:20:36',NULL,'20-07-2023','Wedding Ceremony','Unpaid Leave','I need to attend my sister\'s weeding in upcoming Thursday.','20-07-2023','Rejected'),(0,17,17,'2023-07-07 21:21:20',5,3,'2023-07-07 21:21:32',NULL,'05-05-2023','Test','Sick Leave','Sick (Test)','03-05-2023','Approved'),(0,4,17,'2023-07-07 21:24:18',6,10,'2023-07-07 22:12:48',NULL,'23-06-2023','Trip to Vietnem','Compensatory Leave','I would like to take a trip to Vietnem since I\'ve working non-stop in the past years.','12-06-2023','Approved'),(0,1,17,'2023-07-07 21:57:28',7,3,'2023-07-07 22:13:16',NULL,'15-06-2023','Emergency Case','Paid Leave','I need to go and nurse my father for his emergency health condition.','13-06-2023','Approved'),(4,1,17,'2023-07-07 21:58:30',8,1,'2023-07-07 22:13:34',NULL,'28-06-2023','Workshop','Paid Leave','I want to attend networking workshop for half-day.','28-06-2023','Approved'),(4,1,17,'2023-07-07 22:01:33',9,0,'2023-07-07 22:13:49',NULL,'22-06-2023','Workshop','Compensatory Leave','I would like to attend cyber security event for half-day.','22-06-2023','Approved');
/*!40000 ALTER TABLE `leave_request` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2023-07-08  6:58:36
