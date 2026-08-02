package com.example.controller;

import com.example.pojo.PageResult;
import com.example.pojo.Result;
import com.example.pojo.Student;
import com.example.pojo.StudentQueryParam;
import com.example.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    //分页查询
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam) {
        log.info("分页查询，参数{}", studentQueryParam);
        PageResult<Student> pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }
    //批量删除学员
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids) {
        log.info("批量删除学员，学员ids{}", ids);
        studentService.delete(ids);
        return Result.success();
    }
    //新增学员
    @PostMapping
    public Result save(@RequestBody Student student){
        log.info("新增学员，学员信息{}",student);
        studentService.save(student);
        return Result.success();
    }
    //根据id查询学员
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("查询学员，学员id{}",id);
        Student student = studentService.getInfo(id);
        return Result.success(student);
    }
    //修改学员
    @PutMapping
    public Result update(@RequestBody Student student){
        log.info("修改学员，学员信息{}",student);
        studentService.update(student);
        return Result.success();
    }
    //违纪处理
    @PutMapping("/violation/{id}/{score}")
    public Result updateViolation(@PathVariable Integer id, @PathVariable Integer score){
        log.info("违纪处理，学员id{}，扣分{}",id,score);
        studentService.updateViolation(id, score);
        return Result.success();
    }
}
