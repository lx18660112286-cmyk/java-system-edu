package com.example.exception;

import com.example.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler
    public Result handleException(Exception e){

        log.error("程序好像坏了",e);
        return Result.error("出错了，联系管理员喵");
    }
    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e){
        log.error("程序好像出错了",e);
        String message = e.getMessage();
        String errMsg = "数据已经存在了喵"; // 默认提示

        if (message != null && message.contains("Duplicate entry")) {
            // MySQL错误格式: Duplicate entry 'value' for key 'table.field'
            // 1. 提取重复的值（第一对单引号之间）
            int valueStart = message.indexOf("'") + 1;
            int valueEnd = message.indexOf("'", valueStart);
            String duplicateValue = (valueStart > 0 && valueEnd > valueStart)
                    ? message.substring(valueStart, valueEnd) : "";

            // 2. 提取字段名（for key 'xxx' 中的 xxx）
            String fieldLabel = "";
            int keyStart = message.indexOf("for key '");
            if (keyStart != -1) {
                keyStart += 9; // 跳过 "for key '"
                int keyEnd = message.indexOf("'", keyStart);
                String keyName = message.substring(keyStart, keyEnd);
                if (keyName.contains(".")) {
                    keyName = keyName.substring(keyName.lastIndexOf(".") + 1);
                }
                switch (keyName) {
                    case "phone":    fieldLabel = "手机号"; break;
                    case "username": fieldLabel = "用户名"; break;
                    case "name":     fieldLabel = "名称"; break;
                    default:         fieldLabel = keyName; break;
                }
            }

            errMsg = fieldLabel + duplicateValue + "已经存在了喵";
        }

        return Result.error(errMsg);
    }
}
