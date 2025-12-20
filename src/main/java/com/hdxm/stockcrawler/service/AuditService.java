package com.hdxm.stockcrawler.service;

import com.hdxm.stockcrawler.model.Stock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class AuditService {
    private static final Logger logger = LoggerFactory.getLogger(AuditService.class);
    private static final BigDecimal MIN_VALID_PRICE = new BigDecimal(0.01);
    private static final BigDecimal MAX_VALID_PRICE = new BigDecimal(1000000);

    public List<Stock> auditStockData(List<Stock> rawStocks) {
        logger.info("开始审核股票数据，共 {} 条记录", rawStocks.size());
        List<Stock> validStocks = new ArrayList<>();

        for (Stock stock : rawStocks) {
            if (validateStock(stock)) {
                validStocks.add(stock);
            }
        }

        logger.info("审核完成，有效股票数据 {} 条，无效 {} 条", 
                validStocks.size(), rawStocks.size() - validStocks.size());
        return validStocks;
    }

    private boolean validateStock(Stock stock) {
        try {
            // 验证股票代码格式
            if (!stock.getCode().matches("^[A-Z]{1,5}$")) {
                logger.warn("股票代码格式无效: {}", stock.getCode());
                return false;
            }

            // 验证货币符号
            if (!stock.getCurrencySymbol().equals("$") && !stock.getCurrencySymbol().equals("US$") && !stock.getCurrencySymbol().equals("USD")) {
                logger.warn("货币符号无效: {}", stock.getCurrencySymbol());
                return false;
            }

            // 验证货币名称
            if (!stock.getCurrencyName().equalsIgnoreCase("USD") && !stock.getCurrencyName().equalsIgnoreCase("美元")) {
                logger.warn("货币名称无效: {}", stock.getCurrencyName());
                return false;
            }

            // 验证价格范围
            if (stock.getDollarPrice().compareTo(MIN_VALID_PRICE) < 0 || stock.getDollarPrice().compareTo(MAX_VALID_PRICE) > 0) {
                logger.warn("股票价格超出有效范围: {}", stock.getDollarPrice());
                return false;
            }

            return true;
        } catch (Exception e) {
            logger.error("验证股票数据时发生错误: {}", e.getMessage(), e);
            return false;
        }
    }
}
