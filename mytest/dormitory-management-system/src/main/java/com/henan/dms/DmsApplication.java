package com.henan.dms;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * 宿舍管理系统 - 主启动类
 */
@SpringBootApplication
@MapperScan("com.henan.dms.mapper")
@EnableTransactionManagement
public class DmsApplication {
    public static void main(String[] args) {
        SpringApplication.run(DmsApplication.class, args);
        System.out.println("========================================");
        System.out.println("  高校宿舍管理系统启动成功！");
        System.out.println("  后端地址: http://localhost:8081/dms");
        System.out.println("========================================");
    }
}
