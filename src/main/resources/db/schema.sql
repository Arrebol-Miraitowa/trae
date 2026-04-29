-- 创建数据库
CREATE DATABASE IF NOT EXISTS lawyer_case DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE lawyer_case;

-- 创建案件信息表
CREATE TABLE IF NOT EXISTS case_info (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    case_name VARCHAR(255) NOT NULL COMMENT '案件名称',
    case_type VARCHAR(100) NOT NULL COMMENT '案件类型',
    party_name VARCHAR(100) NOT NULL COMMENT '当事人',
    lawyer_name VARCHAR(100) NOT NULL COMMENT '承办律师',
    case_status VARCHAR(50) NOT NULL DEFAULT '待处理' COMMENT '案件状态',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_case_status (case_status),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='案件信息表';
