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
-- Table structure for table `private_info`
--

DROP TABLE IF EXISTS `private_info`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `private_info` (
  `age` int NOT NULL,
  `account_id` bigint DEFAULT NULL,
  `created_on` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `updated_on` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `address` varchar(255) DEFAULT NULL,
  `certificate_level` varchar(255) DEFAULT NULL,
  `date_of_birth` varchar(255) DEFAULT NULL,
  `emergency_contact_name` varchar(255) DEFAULT NULL,
  `emergency_contact_phone_no` varchar(255) DEFAULT NULL,
  `field_of_study` varchar(255) DEFAULT NULL,
  `gender` varchar(255) DEFAULT NULL,
  `marital_status` varchar(255) DEFAULT NULL,
  `national_id` varchar(255) DEFAULT NULL,
  `nationality` varchar(255) DEFAULT NULL,
  `number_of_children` varchar(255) DEFAULT NULL,
  `phone_no` varchar(255) DEFAULT NULL,
  `place_of_birth` varchar(255) DEFAULT NULL,
  `school_name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_3b2p80p79w8kngn6u23d9ef6d` (`account_id`),
  CONSTRAINT `FKe4eghuh1m3i5p13ep2603bok4` FOREIGN KEY (`account_id`) REFERENCES `account` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `private_info`
--

LOCK TABLES `private_info` WRITE;
/*!40000 ALTER TABLE `private_info` DISABLE KEYS */;
INSERT INTO `private_info` (`age`, `account_id`, `created_on`, `id`, `updated_on`, `address`, `certificate_level`, `date_of_birth`, `emergency_contact_name`, `emergency_contact_phone_no`, `field_of_study`, `gender`, `marital_status`, `national_id`, `nationality`, `number_of_children`, `phone_no`, `place_of_birth`, `school_name`) VALUES (32,1,'2023-07-07 18:58:20',1,'2023-07-07 18:58:20','Ap #749-5567 Nulla Rd.','Bachelor','16-05-1991','Brandon Riggs','09768691580','Computer Science','Male','Single','12/KaMaYa(N)054123','Myanmar','0','09438297862','Yangon','Myanmar Institute of Theology'),(31,2,'2023-07-07 18:58:20',2,'2023-07-07 18:58:20','Ap #550-3190 Lacinia Ave','Bachelor','09-04-1991','Rose Greer','09056670055','Computer Science','Male','Single','12/KaMaYa(N)054123','Myanmar','0','09322418561','Yangon','Myanmar Institute of Theology'),(32,3,'2023-07-07 18:58:20',3,'2023-07-07 18:58:20','215-9555 Ipsum St.','Bachelor','26-07-1990','Ebony Benjamin','09686636858','Computer Science','Male','Single','12/KaMaYa(N)054123','Myanmar','0','09563355240','Yangon','Myanmar Institute of Theology'),(18,4,'2023-07-07 18:58:20',4,'2023-07-07 18:58:20','8398 Sem Ave','Bachelor','22-05-2005','Thane Wall','09912813521','Computer Science','Male','Single','12/KaMaYa(N)054123','Myanmar','0','09491771626','Yangon','Myanmar Institute of Theology'),(27,5,'2023-07-07 18:58:20',5,'2023-07-07 18:58:20','1925 Lacus. Street','Bachelor','30-08-1995','Lacey Stokes','09616945565','Computer Science','Male','Single','12/KaMaYa(N)054123','Myanmar','0','09313338661','Yangon','Myanmar Institute of Theology'),(16,6,'2023-07-07 18:58:20',6,'2023-07-07 18:58:20','225-3596 Nascetur Street','Bachelor','22-02-1999','Sean Santiago','09182856567','Computer Science','Male','Single','12/KaMaYa(N)054123','Myanmar','0','09378833665','Yangon','Myanmar Institute of Theology'),(18,7,'2023-07-07 18:58:20',7,'2023-07-07 18:58:20','9643 Ridiculus St.','Bachelor','13-12-1990','Oren Lowe','09073660277','Computer Science','Male','Single','12/KaMaYa(N)054123','Myanmar','0','09567241234','Yangon','Myanmar Institute of Theology'),(22,8,'2023-07-07 18:58:20',8,'2023-07-07 18:58:20','P.O. Box 432, 5229 Feugiat Rd.','Bachelor','12-07-2003','Upton Bryant','09882411233','Computer Science','Male','Single','12/KaMaYa(N)054123','Myanmar','0','09181890671','Yangon','Myanmar Institute of Theology'),(22,9,'2023-07-07 18:58:20',9,'2023-07-07 18:58:20','107-5915 Quis Rd.','Bachelor','06-07-1999','Robert Henderson','09476330645','Computer Science','Male','Single','12/KaMaYa(N)054123','Myanmar','0','09538584834','Yangon','Myanmar Institute of Theology'),(18,10,'2023-07-07 18:58:20',10,'2023-07-07 18:58:20','441-5022 Maecenas Street','Bachelor','10-01-1994','Asher Strong','09346761687','Computer Science','Male','Single','12/KaMaYa(N)054123','Myanmar','0','09722203661','Yangon','Myanmar Institute of Theology'),(23,11,'2023-07-07 18:58:20',11,'2023-07-07 18:58:20','8396 Varius Ave','Bachelor','30-06-1997','Jaquelyn Schroeder','09749458737','Computer Science','Male','Single','12/KaMaYa(N)054123','Myanmar','0','09109426748','Yangon','Myanmar Institute of Theology'),(23,12,'2023-07-07 18:58:20',12,'2023-07-07 18:58:20','8396 Varius Ave','Bachelor','30-06-1997','Jaquelyn Schroeder','09749458737','Computer Science','Male','Single','12/KaMaYa(N)065234','Myanmar','0','09109426748','Yangon','Myanmar Institute of Theology'),(36,13,'2023-07-07 18:58:20',13,'2023-07-07 18:58:20','603-5426 Ipsum. Rd.','Bachelor','23-10-2005','Hiram Berger','09838668331','Computer Science','Male','Single','12/KaMaYa(N)065234','Myanmar','0','09198552318','Yangon','Myanmar Institute of Theology'),(38,14,'2023-07-07 18:58:20',14,'2023-07-07 18:58:20','8998 Sed St.','Bachelor','13-10-1994','Vance Moody','09813958099','Computer Science','Male','Single','12/KaMaYa(N)065234','Myanmar','0','09738381267','Yangon','Myanmar Institute of Theology'),(20,15,'2023-07-07 18:58:20',15,'2023-07-07 18:58:20','2636 Enim. Av.','Bachelor','27-07-1998','Ray Berg','09004688117','Computer Science','Male','Single','12/KaMaYa(N)065234','Myanmar','0','09665088023','Yangon','Myanmar Institute of Theology'),(38,16,'2023-07-07 18:58:20',16,'2023-07-07 18:58:20','Ap #576-1304 Nascetur Rd.','Bachelor','24-06-2003','Vera Lewis','09031314356','Computer Science','Male','Single','12/KaMaYa(N)065234','Myanmar','0','09212147713','Yangon','Myanmar Institute of Theology'),(21,17,'2023-07-07 18:58:20',17,'2023-07-07 18:58:20','Kamaryut Ts, Yangon','Bachelor','05-12-2001','Aye Yee','0995566373','Computer Science','Male','Single','12/KaMaYa(N)067949','Myanmar','0','09971058319','Phar Khant','Myanmar Institute of Theology'),(23,18,NULL,18,'2023-07-07 22:25:24','Yangon','Bachelor','14/02/2000','Aye Min','09955212256','Business','Male','Married','12/KaMaYa(N)067548','Myanmar','0','09955663256','Mandalay','Yangon Institute of Business');
/*!40000 ALTER TABLE `private_info` ENABLE KEYS */;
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
