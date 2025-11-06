package com.example.itwork.controller;

import com.example.itwork.model.Job;
import com.example.itwork.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 岗位控制器
 */
@RestController
@RequestMapping("/api/jobs")
public class JobController {
    
    @Autowired
    private JobService jobService;
    
    /**
     * 添加岗位
     */
    @PostMapping
    public String addJob(@RequestBody Job job) {
        try {
            jobService.addJob(job);
            return "添加成功";
        } catch (Exception e) {
            return "添加失败：" + e.getMessage();
        }
    }
    
    /**
     * 删除岗位
     */
    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {
        try {
            jobService.deleteJob(id);
            return "删除成功";
        } catch (Exception e) {
            return "删除失败：" + e.getMessage();
        }
    }
    
    /**
     * 更新岗位
     */
    @PutMapping
    public String updateJob(@RequestBody Job job) {
        try {
            jobService.updateJob(job);
            return "更新成功";
        } catch (Exception e) {
            return "更新失败：" + e.getMessage();
        }
    }
    
    /**
     * 根据ID查询岗位
     */
    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {
        return jobService.getJobById(id);
    }
    
    /**
     * 条件查询岗位
     */
    @GetMapping("/search")
    public List<Job> searchJobs(
            @RequestParam(required = false) String companyName,
            @RequestParam(required = false) String jobName,
            @RequestParam(required = false) String salary,
            @RequestParam(required = false) String location) {
        Job job = new Job();
        job.setCompanyName(companyName);
        job.setJobName(jobName);
        job.setSalary(salary);
        job.setLocation(location);
        return jobService.getJobsByCondition(job);
    }
    
    /**
     * 查询所有岗位
     */
    @GetMapping
    public List<Job> getAllJobs() {
        try {
            return jobService.getAllJobs();
        } catch (Exception e) {
            // 记录异常但返回空列表，避免前端500错误
            e.printStackTrace();
            return java.util.Collections.emptyList();
        }
    }
}