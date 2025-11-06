package com.example.itwork.mapper;

import com.example.itwork.model.Job;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 岗位Mapper接口
 */
@Mapper
public interface JobMapper {
    
    /**
     * 添加岗位
     */
    @Insert("INSERT INTO job (company_name, job_name, salary, requirements, description, location, create_time, update_time) " +
            "VALUES (#{companyName}, #{jobName}, #{salary}, #{requirements}, #{description}, #{location}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Job job);
    
    /**
     * 删除岗位
     */
    @Delete("DELETE FROM job WHERE id = #{id}")
    void deleteById(Long id);
    
    /**
     * 更新岗位
     */
    @Update("UPDATE job SET company_name = #{companyName}, job_name = #{jobName}, salary = #{salary}, " +
            "requirements = #{requirements}, description = #{description}, location = #{location}, update_time = #{updateTime} " +
            "WHERE id = #{id}")
    void update(Job job);
    
    /**
     * 根据ID查询岗位
     */
    @Select("SELECT * FROM job WHERE id = #{id}")
    Job selectById(Long id);
    
    /**
     * 查询所有岗位（支持多条件筛选和模糊查询）
     */
    // 使用XML方式实现动态SQL，这里仅定义接口方法
    List<Job> selectByCondition(Job job);
    
    /**
     * 查询所有岗位
     */
    @Select("SELECT * FROM job ORDER BY create_time ASC")
    List<Job> selectAll();
}