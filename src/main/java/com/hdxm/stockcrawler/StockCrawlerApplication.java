package com.hdxm.stockcrawler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StockCrawlerApplication {
    public static void main(String[] args) {
        SpringApplication.run(StockCrawlerApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("美股数据抓取后端服务已成功启动！");
        System.out.println("API接口: http://localhost:8080/api/stocks/us");
        System.out.println("定时任务: 每分钟执行一次美股数据抓取");
        System.out.println("========================================\n");
    }
}
