-- 创建job表
CREATE TABLE IF NOT EXISTS job (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    company_name VARCHAR(100) NOT NULL COMMENT '企业名称',
    job_name VARCHAR(100) NOT NULL COMMENT '岗位名称',
    salary VARCHAR(50) COMMENT '薪资',
    requirements TEXT COMMENT '具体要求',
    description TEXT COMMENT '岗位描述',
    location VARCHAR(100) COMMENT '工作地点',
    create_time DATETIME NOT NULL COMMENT '创建时间',
    update_time DATETIME NOT NULL COMMENT '更新时间'
) COMMENT='岗位信息表';

-- 插入一些测试数据
INSERT INTO job (company_name, job_name, salary, requirements, description, location, create_time, update_time)
VALUES 
('阿里巴巴', 'Java开发工程师', '25K-35K', '3年以上Java开发经验，熟悉Spring Boot', '负责后端系统开发', '杭州', NOW(), NOW()),
('腾讯', '前端开发工程师', '20K-30K', '熟悉React/Vue框架', '负责Web前端开发', '深圳', NOW(), NOW()),
('百度', '全栈开发工程师', '25K-40K', '熟悉前后端开发技术栈', '负责全栈开发工作', '北京', NOW(), NOW());