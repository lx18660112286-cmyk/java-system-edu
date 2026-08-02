package com.example.service;

import com.example.pojo.Emp;
import com.example.pojo.EmpQueryParam;
import com.example.pojo.PageResult;

import java.util.List;

public interface EmpService {
    //分页查询方法
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    void save(Emp emp);
//批量删除员工信息
    void delete(List<Integer> ids);
//根据id查询员工信息
    Emp getInfo(Integer id);

    void update(Emp emp);

    //查询所有员工
    List<Emp> findAll();
}
