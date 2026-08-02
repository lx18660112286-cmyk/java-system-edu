package com.example.service.impl;

import com.example.mapper.DeptMapper;
import com.example.pojo.Dept;
import com.example.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }



    @Override
    public void deleteById(Integer id) {
        deptMapper.deleteById(id);

    }
    @Override
    public void add(Dept dept) {
        //。1.补全基础属性，creatime和updatetime
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());

        //2.调用mapper接口方法插入数据

        deptMapper.insert(dept);

    }

    @Override
    public Dept getById(Integer depId) {
        return deptMapper.getById(depId);
    }

    @Override
    public void update(Dept dept) {
        //补全基础属性-updatetime
        dept.setUpdateTime(LocalDateTime.now());
        //2.调用mapper接口方法更新数据
        deptMapper.update(dept);

    }
}
