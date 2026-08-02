package com.example.mapper;

import com.example.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper {

    //批量插入工作经历
    void insertBatch(List<EmpExpr> exprList);
//根据id删除经历
    void deleteByEmpIds(List<Integer> empIds);
}
