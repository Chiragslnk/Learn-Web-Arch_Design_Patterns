-- ------------------------------------------------------------
-- 1. DATABASE
-- ------------------------------------------------------------
DROP DATABASE IF EXISTS j2ee_7_30_mwf_db; 
DROP USER IF EXISTS 'j2ee_7_30_mwf'@'localhost';

CREATE DATABASE IF NOT EXISTS j2ee_7_30_mwf_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- ------------------------------------------------------------
-- 2. USER & PRIVILEGES
-- ------------------------------------------------------------
CREATE USER IF NOT EXISTS 'j2ee_7_30_mwf'@'localhost'
    IDENTIFIED BY 'j2ee_password';

GRANT ALL PRIVILEGES ON j2ee_7_30_mwf_db.* 
    TO 'j2ee_7_30_mwf'@'localhost';

FLUSH PRIVILEGES;
USE j2ee_7_30_mwf_db;

-- ============================================================
--  CORE TABLE
-- ============================================================

-- ------------------------------------------------------------
--  STUDENT TABLE
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS student (
    student_id      INT            NOT NULL AUTO_INCREMENT, 
    email_id        VARCHAR(100)   NOT NULL,                       
    password        VARCHAR(100)   NOT NULL,
    PRIMARY KEY (student_id),
    UNIQUE KEY uq_student_email (email_id)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_unicode_ci;


-- ------------------------------------------------------------
--  STUDENT ↔ Details
--                          
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS student_details (
student_id int primary key, 
name VARCHAR(50) NOT NULL, -- name, width 50 
family_income DECIMAL(15,2) NOT NULL, -- numeric (money-safe) 
date_of_birth DATE NOT NULL, -- date of birth 
gender CHAR(1) NOT NULL, -- single character (M/F/O) 
address varchar(400) NOT NULL, -- multi-line text 
country VARCHAR(50) NOT NULL, 
foreign key (student_id) references student(student_id) 
)ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


-- ------------------------------------------------------------
--  STUDENT ↔ HOBBY  (one student → many survival hobbies)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS student_hobbies (
student_id INT NOT NULL,
hobby char(25) NOT NULL,
PRIMARY KEY (student_id,hobby), 
foreign key (student_id) references student(student_id) 
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_unicode_ci;

-- ------------------------------------------------------------
--  STUDENT ↔ SUBJECT  (one student → many subjects,
--                         one subject → many students)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS student_subjects (
student_id INT NOT NULL,
subject char(25) NOT NULL,
PRIMARY KEY (student_id,subject), 
foreign key (student_id) references student(student_id) 
)ENGINE=InnoDB
 DEFAULT CHARSET=utf8mb4
 COLLATE=utf8mb4_unicode_ci;


-- ============================================================
--  END OF SCRIPT
-- ============================================================