package com.example.service;

import com.example.pojo.PageResult;
import com.example.pojo.Student;
import com.example.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    //分页查询方法
    PageResult<Student> page(StudentQueryParam studentQueryParam);
    //批量删除学员
    void delete(List<Integer> ids);
    //新增学员
    void save(Student student);
    //根据id查询学员
    Student getInfo(Integer id);
    //修改学员
    void update(Student student);
    //违纪处理
    void updateViolation(Integer id, Integer score);
}
