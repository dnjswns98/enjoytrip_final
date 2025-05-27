SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

DROP SCHEMA if exists `mytrip`;
CREATE SCHEMA IF NOT EXISTS `mytrip` DEFAULT CHARACTER SET utf8 ;
USE `mytrip` ;

-- -----------------------------------------------------
-- Table `mytrip`.`user`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mytrip`.`user` (
  `uid` INT NOT NULL AUTO_INCREMENT,
  `email` VARCHAR(320) NOT NULL,
  `password` VARCHAR(100) NOT NULL,
  `name` VARCHAR(20) NOT NULL,
  `gender` TINYINT NOT NULL,
  `birthdate` DATE NOT NULL,
  `phone` VARCHAR(13) NOT NULL,
  `nickname` VARCHAR(20) NOT NULL,
  `registDateTime` DATETIME NOT NULL,
  `role` ENUM("ADMIN", "GENERAL") NOT NULL,
  `profile` MEDIUMBLOB,
  `refresh` VARCHAR(200),
  PRIMARY KEY (`uid`),
  UNIQUE INDEX `email_UNIQUE` (`email` ASC) VISIBLE,
  UNIQUE INDEX `nickname_UNIQUE` (`nickname` ASC) VISIBLE,
  UNIQUE INDEX `phone_UNIQUE` (`phone` ASC) VISIBLE)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mytrip`.`plan`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mytrip`.`plan` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `user_uid` INT NOT NULL,
  `desc` VARCHAR(500) NOT NULL,
  `createDateTime` DATETIME NOT NULL,
  `modifyDateTime` DATETIME NOT NULL,
  `title` VARCHAR(100) NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_plan_user_idx` (`user_uid` ASC) VISIBLE,
  CONSTRAINT `fk_plan_user`
    FOREIGN KEY (`user_uid`)
    REFERENCES `mytrip`.`user` (`uid`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION
) ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mytrip`.`guguns`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mytrip`.`guguns` (
  `no` INT NOT NULL AUTO_INCREMENT COMMENT '구군번호',
  `sido_code` INT NOT NULL COMMENT '시도코드',
  `gugun_code` INT NOT NULL COMMENT '구군코드',
  `gugun_name` VARCHAR(20) NULL DEFAULT NULL COMMENT '구군이름',
  PRIMARY KEY (`no`),
  INDEX `guguns_sido_to_sidos_cdoe_fk_idx` (`sido_code` ASC) VISIBLE,
  INDEX `gugun_code_idx` (`gugun_code` ASC) VISIBLE,
  CONSTRAINT `guguns_sido_to_sidos_cdoe_fk`
    FOREIGN KEY (`sido_code`)
    REFERENCES `mytrip`.`sidos` (`sido_code`))
ENGINE = InnoDB
AUTO_INCREMENT = 469
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci
COMMENT = '구군정보테이블';

-- -----------------------------------------------------
-- Table `mytrip`.`sidos`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mytrip`.`sidos` (
  `no` INT NOT NULL AUTO_INCREMENT COMMENT '시도번호',
  `sido_code` INT NOT NULL COMMENT '시도코드',
  `sido_name` VARCHAR(20) NULL DEFAULT NULL COMMENT '시도이름',
  PRIMARY KEY (`no`),
  UNIQUE INDEX `sido_code_UNIQUE` (`sido_code` ASC) VISIBLE)
ENGINE = InnoDB
AUTO_INCREMENT = 35
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci
COMMENT = '시도정보테이블';


-- -----------------------------------------------------
-- Table `mytrip`.`contenttypes`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mytrip`.`contenttypes` (
  `content_type_id` INT NOT NULL AUTO_INCREMENT COMMENT '콘텐츠타입번호',
  `content_type_name` VARCHAR(45) NULL DEFAULT NULL COMMENT '콘텐츠타입이름',
  PRIMARY KEY (`content_type_id`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci
COMMENT = '콘텐츠타입정보테이블';


SET FOREIGN_KEY_CHECKS = 0;
-- -----------------------------------------------------
-- Table `mytrip`.`attractions`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mytrip`.`attractions` (
  `no` INT NOT NULL AUTO_INCREMENT COMMENT '명소코드',
  `content_id` INT NULL DEFAULT NULL COMMENT '콘텐츠번호',
  `title` VARCHAR(500) NULL DEFAULT NULL COMMENT '명소이름',
  `content_type_id` INT NULL DEFAULT NULL COMMENT '콘텐츠타입',
  `area_code` INT NULL DEFAULT NULL COMMENT '시도코드',
  `si_gun_gu_code` INT NULL DEFAULT NULL COMMENT '구군코드',
  `first_image1` VARCHAR(100) NULL DEFAULT NULL COMMENT '이미지경로1',
  `first_image2` VARCHAR(100) NULL DEFAULT NULL COMMENT '이미지경로2',
  `map_level` INT NULL DEFAULT NULL COMMENT '줌레벨',
  `latitude` DECIMAL(20,17) NULL DEFAULT NULL COMMENT '위도',
  `longitude` DECIMAL(20,17) NULL DEFAULT NULL COMMENT '경도',
  `tel` VARCHAR(20) NULL DEFAULT NULL COMMENT '전화번호',
  `addr1` VARCHAR(100) NULL DEFAULT NULL COMMENT '주소1',
  `addr2` VARCHAR(100) NULL DEFAULT NULL COMMENT '주소2',
  `homepage` VARCHAR(1000) NULL DEFAULT NULL COMMENT '홈페이지',
  `overview` VARCHAR(10000) NULL DEFAULT NULL COMMENT '설명',
  `ishotplace` TINYINT NOT NULL DEFAULT 0,
  PRIMARY KEY (`no`),
  INDEX `attractions_typeid_to_types_typeid_fk_idx` (`content_type_id` ASC) VISIBLE,
  INDEX `attractions_sido_to_sidos_code_fk_idx` (`area_code` ASC) VISIBLE,
  INDEX `attractions_sigungu_to_guguns_gugun_fk_idx` (`si_gun_gu_code` ASC) VISIBLE, 
  CONSTRAINT `attractions_area_to_sidos_code_fk`
    FOREIGN KEY (`area_code`)
    REFERENCES `mytrip`.`sidos` (`sido_code`),
 CONSTRAINT `attractions_sigungu_to_guguns_gugun_fk`
   FOREIGN KEY (`si_gun_gu_code`)
   REFERENCES `mytrip`.`guguns` (`gugun_code`),
  CONSTRAINT `attractions_typeid_to_types_typeid_fk`
    FOREIGN KEY (`content_type_id`)
    REFERENCES `mytrip`.`contenttypes` (`content_type_id`))
ENGINE = InnoDB
AUTO_INCREMENT = 107559
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci
COMMENT = '명소정보테이블';


-- -----------------------------------------------------
-- Table `mytrip`.`path`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mytrip`.`path` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `plan_id` INT NOT NULL,
  `order` INT NOT NULL,
  `attractions_no` INT NOT NULL,
  `attractions_title` VARCHAR(200) NOT NULL,
  `desc` VARCHAR(100) NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_path_plan1_idx` (`plan_id` ASC) VISIBLE,
  INDEX `fk_path_attractions1_idx` (`attractions_no` ASC) VISIBLE,
  CONSTRAINT `fk_path_plan1`
    FOREIGN KEY (`plan_id`)
    REFERENCES `mytrip`.`plan` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_path_attractions1`
    FOREIGN KEY (`attractions_no`)
    REFERENCES `mytrip`.`attractions` (`no`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `mytrip`.`category`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mytrip`.`category` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE INDEX `name_UNIQUE` (`name` ASC) VISIBLE)
ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `mytrip`.`board`
-- -----------------------------------------------------

CREATE TABLE IF NOT EXISTS `mytrip`.`board` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `user_uid` INT NOT NULL,
  `title` VARCHAR(100) NOT NULL,
  `content` VARCHAR(500) NOT NULL,
  `createDateTime` DATETIME NOT NULL,
  `modifyDateTime` DATETIME NOT NULL,
  `category_id` INT NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_board_user1_idx` (`user_uid` ASC) VISIBLE,
  INDEX `fk_board_category1_idx` (`category_id` ASC) VISIBLE,
  CONSTRAINT `fk_board_user1`
    FOREIGN KEY (`user_uid`)
    REFERENCES `mytrip`.`user` (`uid`),
  CONSTRAINT `fk_board_category1`
    FOREIGN KEY (`category_id`)
    REFERENCES `mytrip`.`category` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `mytrip`.`review`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mytrip`.`review` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `user_uid` INT NOT NULL,
  `board_id` INT NOT NULL,
  `content` VARCHAR(100) NOT NULL,
  `createDateTime` DATETIME NOT NULL,
  `modifyDateTime` DATETIME NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_user_has_board_board1_idx` (`board_id` ASC) VISIBLE,
  INDEX `fk_user_has_board_user1_idx` (`user_uid` ASC) VISIBLE,
  CONSTRAINT `fk_user_has_board_user1`
    FOREIGN KEY (`user_uid`)
    REFERENCES `mytrip`.`user` (`uid`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_user_has_board_board1`
    FOREIGN KEY (`board_id`)
    REFERENCES `mytrip`.`board` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mytrip`.`boardfile`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mytrip`.`boardfile` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `board_id` INT NOT NULL,
  `originfile` VARCHAR(300) NOT NULL,
  `savefolder` VARCHAR(45) NOT NULL,
  `savefile` VARCHAR(36) NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_file_board1_idx` (`board_id` ASC) VISIBLE,
  CONSTRAINT `fk_file_board1`
    FOREIGN KEY (`board_id`)
    REFERENCES `mytrip`.`board` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mytrip`.`notice`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mytrip`.`notice` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `title` VARCHAR(100) NOT NULL,
  `content` VARCHAR(500) NOT NULL,
  `createDateTime` VARCHAR(45) NOT NULL,
  `modifyDateTime` VARCHAR(45) NOT NULL,
  PRIMARY KEY (`id`))
ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `mytrip`.`noticefile`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `mytrip`.`noticefile` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `notice_id` INT NOT NULL,
  `originfile` VARCHAR(300) NOT NULL,
  `savefolder` VARCHAR(45) NOT NULL,
  `savefile` VARCHAR(36) NOT NULL,
  PRIMARY KEY (`id`),
  INDEX `fk_noticefile_notice1_idx` (`notice_id` ASC) VISIBLE,
  CONSTRAINT `fk_noticefile_notice1`
    FOREIGN KEY (`notice_id`)
    REFERENCES `mytrip`.`notice` (`id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

USE `mytrip` ;

SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
