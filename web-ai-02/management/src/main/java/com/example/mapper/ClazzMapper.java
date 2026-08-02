package com.example.mapper;

import com.example.pojo.Clazz;
import com.example.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.List;

@Mapper
public interface ClazzMapper {
    //分页查询（带筛选条件）
    public List<Clazz> list(ClazzQueryParam clazzQueryParam);
    //根据id删除班级
    void deleteById(Integer id);
    //新增班级
    @Options(useGeneratedKeys = true,keyProperty = "id")
    @Insert("insert into clazz(name, room, begin_date, end_date, master_id, subject, create_time, update_time) " +
            "values (#{name},#{room},#{beginDate},#{endDate},#{masterId},#{subject},#{createTime},#{updateTime})")
    void insert(Clazz clazz);
    //根据id查询班级
    Clazz getById(Integer id);
    //修改班级
    void updateById(Clazz clazz);
    //查询所有班级
    List<Clazz> findAll();
}
