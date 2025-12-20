package com.hdxm.stockcrawler.controller;

import com.hdxm.stockcrawler.model.Stock;
import com.hdxm.stockcrawler.service.ScheduledTaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/stocks")
public class StockController {
    private static final Logger logger = LoggerFactory.getLogger(StockController.class);

    @Autowired
    private ScheduledTaskService scheduledTaskService;

    @GetMapping("/us")
    public ResponseEntity<List<Stock>> getUSStocks() {
        logger.info("收到获取美股数据的请求");
        try {
            List<Stock> stocks = scheduledTaskService.getLatestStockData();
            if (stocks.isEmpty()) {
                logger.warn("当前没有可用的股票数据");
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            logger.info("返回 {} 条美股数据", stocks.size());
            return new ResponseEntity<>(stocks, HttpStatus.OK);
        } catch (Exception e) {
            logger.error("处理获取美股数据请求时发生错误: {}", e.getMessage(), e);
            throw e;
        }
    }
}
