-- 初始化数据库结构和基础数据
-- 目标数据库需事先创建，例如：library_db

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS borrow_record;
DROP TABLE IF EXISTS reservation;
DROP TABLE IF EXISTS book;
DROP TABLE IF EXISTS category;
DROP TABLE IF EXISTS system_setting;
DROP TABLE IF EXISTS user;

CREATE TABLE user (
  id            BIGINT AUTO_INCREMENT PRIMARY KEY,
  username      VARCHAR(64) NOT NULL UNIQUE,
  password      VARCHAR(255) NOT NULL,
  full_name     VARCHAR(100),
  email         VARCHAR(100),
  role          VARCHAR(32) NOT NULL DEFAULT 'USER', -- ADMIN / USER
  status        VARCHAR(32) NOT NULL DEFAULT 'ACTIVE',
  created_at    TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at    TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE category (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  name        VARCHAR(100) NOT NULL UNIQUE,
  description VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE book (
  id               BIGINT AUTO_INCREMENT PRIMARY KEY,
  title            VARCHAR(200) NOT NULL,
  author           VARCHAR(200),
  isbn             VARCHAR(50),
  description      TEXT,
  category_id      BIGINT,
  total_copies     INT NOT NULL DEFAULT 1,
  available_copies INT NOT NULL DEFAULT 1,
  publish_date     DATE,
  cover_image      VARCHAR(255),
  created_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT fk_book_category FOREIGN KEY (category_id) REFERENCES category(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE borrow_record (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id      BIGINT NOT NULL,
  book_id      BIGINT NOT NULL,
  borrow_date  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  due_date     DATETIME NOT NULL,
  return_date  DATETIME,
  status       VARCHAR(32) NOT NULL DEFAULT 'BORROWED', -- BORROWED / RETURNED / OVERDUE
  renew_count  INT NOT NULL DEFAULT 0,
  CONSTRAINT fk_borrow_user FOREIGN KEY (user_id) REFERENCES user(id),
  CONSTRAINT fk_borrow_book FOREIGN KEY (book_id) REFERENCES book(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE reservation (
  id               BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id          BIGINT NOT NULL,
  book_id          BIGINT NOT NULL,
  reservation_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  status           VARCHAR(32) NOT NULL DEFAULT 'PENDING', -- PENDING / COMPLETED / CANCELLED
  CONSTRAINT fk_reservation_user FOREIGN KEY (user_id) REFERENCES user(id),
  CONSTRAINT fk_reservation_book FOREIGN KEY (book_id) REFERENCES book(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE system_setting (
  id            BIGINT AUTO_INCREMENT PRIMARY KEY,
  setting_key   VARCHAR(100) NOT NULL UNIQUE,
  setting_value VARCHAR(500),
  description   VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 初始化分类
INSERT INTO category (name, description) VALUES
('计算机', '计算机科学与技术相关书籍'),
('文学', '中外文学作品'),
('历史', '历史类书籍'),
('科学', '自然科学相关书籍');

-- 初始化图书
INSERT INTO book (title, author, isbn, description, category_id, total_copies, available_copies, publish_date)
VALUES
('Java 编程思想', 'Bruce Eckel', '9787111213826', '经典 Java 编程书籍', 1, 5, 5, '2010-01-01'),
('三体', '刘慈欣', '9787536692930', '著名科幻小说《三体》', 2, 3, 3, '2008-01-01'),
('全球通史', '斯塔夫里阿诺斯', '9787300058227', '从史前到21世纪的世界历史', 3, 2, 2, '2000-01-01');

-- 初始化系统设置
INSERT INTO system_setting (setting_key, setting_value, description) VALUES
('borrow_days_default', '30', '默认借阅天数'),
('max_renew_times', '2', '最大续借次数');

-- 初始化管理员账号（用户名：admin 密码：admin123）
INSERT INTO user (username, password, full_name, email, role, status)
VALUES ('admin', 'admin123', '系统管理员', 'admin@example.com', 'ADMIN', 'ACTIVE');

SET FOREIGN_KEY_CHECKS = 1;

