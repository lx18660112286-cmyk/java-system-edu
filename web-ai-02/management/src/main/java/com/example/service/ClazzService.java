package com.example.service;

import com.example.pojo.Clazz;
import com.example.pojo.ClazzQueryParam;
import com.example.pojo.PageResult;
import java.util.List;

public interface ClazzService {
    //分页查询方法
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);
    //根据id删除班级
    void delete(Integer id);
    //新增班级
    void save(Clazz clazz);
    //根据id查询班级
    Clazz getInfo(Integer id);
    //修改班级
    void update(Clazz clazz);
    //查询所有班级
    List<Clazz> findAll();
}
