package com.example.service;

import com.example.pojo.EmpLog;
import com.example.pojo.PageResult;

public interface EmpLogService {
    void insertLog(EmpLog empLog);
    //分页查询日志
    PageResult<EmpLog> page(Integer page, Integer pageSize);
}
