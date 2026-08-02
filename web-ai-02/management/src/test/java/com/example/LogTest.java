package com.example;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;

public class LogTest {
    private static final Logger log = LoggerFactory.getLogger(LogTest.class);
    @Test
    public void testlog(){
        //System.out.println(LocalDateTime.now()+":开始计算...");
        log.debug("开始计算...");
        int sum = 0;
        int[] nums = {1,2,32,45,5,6,353,8,9,110};
        for (int num:nums){
            sum += num;
        }
        //System.out.println("计算结果为"+sum);
        //System.out.println(LocalDateTime.now()+":计算结束...");
        log.info("计算结果为"+sum);
        log.debug("计算结束...");
        }
}
