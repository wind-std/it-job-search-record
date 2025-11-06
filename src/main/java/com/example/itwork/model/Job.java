package com.example.itwork.model;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 岗位实体类
 */
@Data
public class Job {
    private Long id;            // 主键ID
    private String companyName; // 企业名称
    private String jobName;     // 岗位名称
    private String salary;      // 薪资
    private String requirements; // 具体要求
    private String description; // 岗位描述
    private String location;    // 工作地点
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
}