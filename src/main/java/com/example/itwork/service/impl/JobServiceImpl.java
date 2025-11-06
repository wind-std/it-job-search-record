package com.example.itwork.service.impl;

import com.example.itwork.mapper.JobMapper;
import com.example.itwork.model.Job;
import com.example.itwork.service.JobService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 岗位服务实现类
 */
@Service
public class JobServiceImpl implements JobService {
    private static final Logger logger = LoggerFactory.getLogger(JobServiceImpl.class);
    
    @Autowired
    private JobMapper jobMapper;
    
    @Override
    public void addJob(Job job) {
        // 设置创建和更新时间
        LocalDateTime now = LocalDateTime.now();
        job.setCreateTime(now);
        job.setUpdateTime(now);
        jobMapper.insert(job);
    }
    
    @Override
    public void deleteJob(Long id) {
        jobMapper.deleteById(id);
    }
    
    @Override
    public void updateJob(Job job) {
        // 更新时间
        job.setUpdateTime(LocalDateTime.now());
        jobMapper.update(job);
    }
    
    @Override
    public Job getJobById(Long id) {
        return jobMapper.selectById(id);
    }
    
    @Override
    public List<Job> getJobsByCondition(Job job) {
        return jobMapper.selectByCondition(job);
    }
    
    @Override
    public List<Job> getAllJobs() {
        try {
            logger.info("开始查询所有岗位数据");
            List<Job> jobs = jobMapper.selectAll();
            logger.info("查询完成，共获取 {} 条岗位数据", jobs.size());
            return jobs;
        } catch (Exception e) {
            logger.error("查询所有岗位数据时发生错误", e);
            throw e;
        }
    }
}