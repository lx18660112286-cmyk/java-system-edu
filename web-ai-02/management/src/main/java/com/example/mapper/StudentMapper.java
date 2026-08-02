package com.example.mapper;

import com.example.pojo.Student;
import com.example.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    //分页查询（带筛选条件）
    public List<Student> list(StudentQueryParam studentQueryParam);
    //批量删除学员
    void deleteByIds(List<Integer> ids);
    //新增学员
    @Options(useGeneratedKeys = true,keyProperty = "id")
    @Insert("insert into student(name, no, gender, phone, id_card, is_college, address, degree, graduation_date, clazz_id, violation_count, violation_score, create_time, update_time) " +
            "values (#{name},#{no},#{gender},#{phone},#{idCard},#{isCollege},#{address},#{degree},#{graduationDate},#{clazzId},#{violationCount},#{violationScore},#{createTime},#{updateTime})")
    void insert(Student student);
    //根据id查询学员
    Student getById(Integer id);
    //修改学员
    void updateById(Student student);
    //违纪处理（违纪次数+1，违纪扣分+score）
    @Update("update student set violation_count = violation_count + 1, violation_score = violation_score + #{score}, update_time = now() where id = #{id}")
    void updateViolation(@Param("id") Integer id, @Param("score") Integer score);
    //统计学员学历人数
    List<Map<String,Object>> countStudentDegreeData();
    //统计班级人数
    List<Map<String,Object>> countStudentCountData();
}
