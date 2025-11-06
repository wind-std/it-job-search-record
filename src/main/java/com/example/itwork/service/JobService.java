package com.example.itwork.service;

import com.example.itwork.model.Job;

import java.util.List;

/**
 * 岗位服务接口
 */
public interface JobService {
    
    /**
     * 添加岗位
     */
    void addJob(Job job);
    
    /**
     * 删除岗位
     */
    void deleteJob(Long id);
    
    /**
     * 更新岗位
     */
    void updateJob(Job job);
    
    /**
     * 根据ID查询岗位
     */
    Job getJobById(Long id);
    
    /**
     * 根据条件查询岗位
     */
    List<Job> getJobsByCondition(Job job);
    
    /**
     * 查询所有岗位
     */
    List<Job> getAllJobs();
}