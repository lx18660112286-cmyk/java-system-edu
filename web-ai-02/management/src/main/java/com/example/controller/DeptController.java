package com.example.controller;

import com.example.pojo.Dept;
import com.example.pojo.Result;
import com.example.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
public class DeptController {
    //private static final Logger log = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;
    //@RequestMapping(value = "/depts",method = RequestMethod.GET)
    @GetMapping("/depts")
    public Result list(){
        //System.out.println("查询全部部门数据");
        log.info("查询全部部门数据");
        List<Dept> deptlist=deptService.findAll();
        return Result.success(deptlist);

    }
    /*DeleteMapping("/depts")
    public Result delete(HttpServletRequest request){
        String id = request.getParameter("id");
        Integer.parseInt( id);
        System.out.println("删除部门数据"+id);
        return Result.success();*/
    @DeleteMapping("/depts")
    public Result delete(@RequestParam("id") Integer id){
        //System.out.println("删除部门数据"+id);
        log.info("删除部门数据{}",id);
        deptService.deleteById(id);
        return Result.success();
    }
    //新增部门
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept){
        //System.out.println("新增部门:"+dept);
        log.info("新增部门{}",dept);
        deptService.add(dept);
        return Result.success();
    }
    //根据id查询部门
    @GetMapping("/depts/{id}")
    public Result getInfo(@PathVariable("id")Integer depId){
        //System.out.println("查询部门id:"+depId);
        log.info("查询部门id{}",depId);
        Dept dept=deptService.getById(depId);
        return Result.success(dept);
    }
    //修改部门
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept){
        //System.out.println("修改部门:"+dept);
        log.info("修改部门{}",dept);
        deptService.update(dept);
        return Result.success();
    }
}
