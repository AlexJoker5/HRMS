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
-- Table structure for table `account`
--

DROP TABLE IF EXISTS `account`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `account` (
  `leave_balance` decimal(5,1) DEFAULT '2.0',
  `role` tinyint DEFAULT NULL,
  `created_on` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `department_id` bigint DEFAULT NULL,
  `id` bigint NOT NULL AUTO_INCREMENT,
  `updated_on` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `email` varchar(255) NOT NULL,
  `first_name` varchar(255) DEFAULT NULL,
  `last_name` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT '$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm',
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK_q0uja26qgu1atulenwup9rxyr` (`email`),
  KEY `FK5l70ejb7b4p3fvj8as9clgtwo` (`department_id`),
  CONSTRAINT `FK5l70ejb7b4p3fvj8as9clgtwo` FOREIGN KEY (`department_id`) REFERENCES `department` (`id`),
  CONSTRAINT `account_chk_1` CHECK ((`role` between 0 and 2))
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `account`
--

LOCK TABLES `account` WRITE;
/*!40000 ALTER TABLE `account` DISABLE KEYS */;
INSERT INTO `account` (`leave_balance`, `role`, `created_on`, `department_id`, `id`, `updated_on`, `email`, `first_name`, `last_name`, `password`) VALUES (2.0,0,'2023-07-07 18:58:20',4,1,'2023-07-07 18:58:20','employee@gmail.com','Salai','CT','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,0,'2023-07-07 18:58:20',1,2,'2023-07-07 18:58:20','parturient@gmail.com','Lunea','Mclean','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,0,'2023-07-07 18:58:20',2,3,'2023-07-07 18:58:20','ornare.placerat@gmail.com','Colin','Wright','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,0,'2023-07-07 18:58:20',3,4,'2023-07-07 18:58:20','integer.id@gmail.com','Eve','Sanchez','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,0,'2023-07-07 18:58:20',1,5,'2023-07-07 18:58:20','diam.vel.arcu@gmail.com','Merritt','Boyle','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,0,'2023-07-07 18:58:20',2,6,'2023-07-07 18:58:20','etiam.ligula.tortor@gmail.com','Logan','Houston','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,0,'2023-07-07 18:58:20',4,7,'2023-07-07 18:58:20','magna@gmail.com','Juliet','Webb','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,0,'2023-07-07 18:58:20',3,8,'2023-07-07 18:58:20','adipiscing.ligula@gmail.com','Aline','Alexander','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,0,'2023-07-07 18:58:20',3,9,'2023-07-07 18:58:20','fusce.mollis@gmail.com','Inez','Lopez','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,0,'2023-07-07 18:58:20',1,10,'2023-07-07 18:58:20','sollicitudin.adipiscing.ligula@gmail.com','Martina','Woodward','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,0,'2023-07-07 18:58:20',4,11,'2023-07-07 18:58:20','aliquet.lobortis@gmail.com','Tatiana','Williamson','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,1,'2023-07-07 18:58:20',5,12,'2023-07-07 18:58:20','christikai2001@gmail.com','Salai','Christopher','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,1,'2023-07-07 18:58:20',5,13,'2023-07-07 18:58:20','placerat.augue@gmail.com','Jana','Farmer','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,1,'2023-07-07 18:58:20',5,14,'2023-07-07 18:58:20','dictum.magna@gmail.com','Kameko','Ruiz','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,1,'2023-07-07 18:58:20',5,15,'2023-07-07 18:58:20','vulputate.eu.odio@gmail.com','Selma','Ramsey','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,1,'2023-07-07 18:58:20',5,16,'2023-07-07 18:58:20','massa.vestibulum@gmail.com','Rosalyn','Cook','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(2.0,2,'2023-07-07 18:58:20',4,17,'2023-07-07 18:58:20','admin@gmail.com','Christopher','LT','$2a$10$znY.7.pp1dEffKXV/vuF5OPomqQyqx2GacAqhb8CDH/D4DucEPHkm'),(0.0,0,NULL,11,18,'2023-07-07 23:34:57','kyawzalin@gmail.com','Kyaw Zaw ','Lin','$2a$10$z4E0kh0wuSMteED0SlwF8.L5NygOZ2iNJo0xK49D2pKAKCkf16gnu');
/*!40000 ALTER TABLE `account` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2023-07-08  6:58:37
