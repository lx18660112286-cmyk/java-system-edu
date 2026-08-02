package com.example.mapper;

import com.example.pojo.Emp;
import com.example.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
//操作员工基本信息
public interface EmpMapper {

    //分页查询（带筛选条件）
    public List<Emp> list(EmpQueryParam empQueryParam);

    //查询所有员工
    @Select("select id, name from emp")
    List<Emp> findAll();
    @Options(useGeneratedKeys = true,keyProperty = "id")

    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) "+"values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);
//根据id批量删除员工基本信息
    void deleteByIds(List<Integer> ids);
//根据id查询员工信息以及工作信息
    Emp getById(Integer id);
//根据id更新员工基本信息
    void updateById(Emp emp);
    //统计员工职位人数
    List<Map<String,Object>> countEmpJobData();
//统计员工性别人数
    List<Map<String, Object>> countEmpGenderData();
}
