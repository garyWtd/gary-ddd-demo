package com.example;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Application {
    public static void main(String[] args) {
        // 加载Spring配置文件
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext(
                "classpath:spring/applicationContext.xml");
        context.start();
        System.out.println("应用已启动");

        // 保持应用运行
        try {
            System.in.read();
        } catch (Exception e) {
            e.printStackTrace();
        }

        context.close();
    }
}