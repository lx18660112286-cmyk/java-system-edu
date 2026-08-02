package com.example.mapper;

import com.example.pojo.EmpLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface EmpLogMapper {
    @Insert("insert into emp_log(operate_time,info) values(#{operateTime},#{info})")
    public void insert(EmpLog empLog);
    //分页查询日志
    @Select("select * from emp_log order by operate_time desc")
    List<EmpLog> list();
}
