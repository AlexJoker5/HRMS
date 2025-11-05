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
-- Table structure for table `job_profile_info`
--

DROP TABLE IF EXISTS `job_profile_info`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `job_profile_info` (
  `salary` int NOT NULL,
  `account_id` bigint DEFAULT NULL,
  `created_on` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `updated_on` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `job_title` varchar(255) DEFAULT NULL,
  `work_email` varchar(255) DEFAULT NULL,
  `work_phone_no` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_qcimooqk6g5qd4ch8w6dq9mse` (`account_id`),
  CONSTRAINT `FKmpa7s41pgeld9kqf9t5kvar8i` FOREIGN KEY (`account_id`) REFERENCES `account` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `job_profile_info`
--

LOCK TABLES `job_profile_info` WRITE;
/*!40000 ALTER TABLE `job_profile_info` DISABLE KEYS */;
INSERT INTO `job_profile_info` (`salary`, `account_id`, `created_on`, `id`, `updated_on`, `job_title`, `work_email`, `work_phone_no`) VALUES (800000,1,'2023-07-07 18:58:20',1,'2023-07-07 18:58:20','Tech Lead','enim@gmail.org','09637807257'),(1100000,2,'2023-07-07 18:58:20',2,'2023-07-07 18:58:20','Software Engineer','ac.mattis@gmail.org','09616149064'),(400000,3,'2023-07-07 18:58:20',3,'2023-07-07 18:58:20','Software Engineer','nullam.velit.dui@gmail.org','09782769847'),(1800000,4,'2023-07-07 18:58:20',4,'2023-07-07 18:58:20','Software Engineer','quam.elementum@gmail.org','09688473767'),(1300000,5,'2023-07-07 18:58:20',5,'2023-07-07 18:58:20','Software Engineer','ut.erat@gmail.org','09589985241'),(1300000,6,'2023-07-07 18:58:20',6,'2023-07-07 18:58:20','Software Engineer','duis.cursus@gmail.org','09225850352'),(1400000,7,'2023-07-07 18:58:20',7,'2023-07-07 18:58:20','Software Engineer','enim.nec@gmail.com','09832264316'),(700000,8,'2023-07-07 18:58:20',8,'2023-07-07 18:58:20','Software Engineer','nunc@gmail.org','09632349643'),(1800000,9,'2023-07-07 18:58:20',9,'2023-07-07 18:58:20','Software Engineer','hendrerit.donec@gmail.com','09221279701'),(1300000,10,'2023-07-07 18:58:20',10,'2023-07-07 18:58:20','Software Engineer','sed.hendrerit@gmail.org','09527372686'),(600000,11,'2023-07-07 18:58:20',11,'2023-07-07 18:58:20','Software Engineer','sed.pede@gmail.org','09122365543'),(650000,12,'2023-07-07 18:58:20',12,'2023-07-07 18:58:20','Software Engineer','sed.pede@gmail.org','09122365543'),(1750000,13,'2023-07-07 18:58:20',13,'2023-07-07 18:58:20','Software Engineer','sed.eget@gmail.com','09627678721'),(900000,14,'2023-07-07 18:58:20',14,'2023-07-07 18:58:20','Software Engineer','arcu.sed@gmail.org','09475004346'),(1850000,15,'2023-07-07 18:58:20',15,'2023-07-07 18:58:20','Software Engineer','convallis.est@gmail.org','09290265842'),(650000,16,'2023-07-07 18:58:20',16,'2023-07-07 18:58:20','Software Engineer','mauris.elit@gmail.org','09464381620'),(350000,17,'2023-07-07 18:58:20',17,'2023-07-07 18:58:20','Web Developer','christopherlonetoe.openfor@gmail.com','09971058319'),(1500000,18,NULL,18,'2023-07-07 22:25:24','Business Analyzt','kyawzawlin.open@gmail.com','09955663256');
/*!40000 ALTER TABLE `job_profile_info` ENABLE KEYS */;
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
