package com.example.szc1;

import java.io.UnsupportedEncodingException;
import java.io.PrintStream;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot应用启动类
 */
@SpringBootApplication
public class Szc1Application {
    
    public static void main(String[] args) {
        // 设置系统输出流和错误流编码为UTF-8，解决Windows控制台乱码问题
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
            System.setErr(new PrintStream(System.err, true, "UTF-8"));
            // 设置系统属性，确保控制台使用UTF-8编码
            System.setProperty("file.encoding", "UTF-8");
            System.setProperty("console.encoding", "UTF-8");
            System.setProperty("stdout.encoding", "UTF-8");
            System.setProperty("stderr.encoding", "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        
        System.out.println("====================================");
        System.out.println("    SZC1 用户管理系统启动中...     ");
        System.out.println("====================================");
        System.out.println("访问地址: http://localhost:8080");
        System.out.println("API文档: http://localhost:8080/swagger-ui/index.html");
        System.out.println("H2控制台: http://localhost:8080/h2-console");
        System.out.println("API规范: http://localhost:8080/v3/api-docs");
        System.out.println("====================================");
        
        SpringApplication.run(Szc1Application.class, args);
        
        System.out.println("SZC1应用启动成功！");
    }
}