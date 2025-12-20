package com.hdxm.stockcrawler.service;

import com.hdxm.stockcrawler.exception.CrawlerException;
import com.hdxm.stockcrawler.model.Stock;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

@Service
public class CrawlerService {
    private static final Logger logger = LoggerFactory.getLogger(CrawlerService.class);
    // Alpha Vantage API - 需要注册获取免费API密钥
    private static final String API_KEY = "demo"; // 使用demo密钥进行测试
    private static final String TARGET_URL = "https://www.alphavantage.co/query?function=TOP_GAINERS_LOSERS&apikey=" + API_KEY;
    private static final int MAX_STOCKS = 10;
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public List<Stock> crawlStockData() {
        logger.info("开始抓取美股数据...");
        List<Stock> stocks = new ArrayList<>();

        try {
            // 发送HTTP请求
            URL url = new URL(TARGET_URL);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");
            connection.setConnectTimeout(30000);
            connection.setReadTimeout(30000);

            // 读取响应
            int responseCode = connection.getResponseCode();
            if (responseCode != 200) {
                throw new Exception("HTTP请求失败，状态码: " + responseCode);
            }

            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // 解析JSON响应
            JsonNode rootNode = objectMapper.readTree(response.toString());
            JsonNode topGainers = rootNode.path("top_gainers");

            logger.info("找到 {} 条涨幅居前的股票记录", topGainers.size());

            int count = 0;
            for (JsonNode stockNode : topGainers) {
                if (count >= MAX_STOCKS) {
                    break;
                }

                try {
                    String code = stockNode.path("ticker").asText().trim();
                    String priceText = stockNode.path("price").asText().trim().replaceAll("[\\$,]", "");
                    BigDecimal dollarPrice = new BigDecimal(priceText);

                    // Alpha Vantage API 返回的美国股票都是以美元计价
                    Stock stock = new Stock(code, "$", "USD", dollarPrice);
                    stocks.add(stock);
                    count++;
                } catch (Exception e) {
                    logger.error("解析股票数据失败: {}", e.getMessage(), e);
                    continue;
                }
            }

            logger.info("成功抓取 {} 条有效股票数据", stocks.size());
            return stocks;
        } catch (Exception e) {
            logger.error("API数据抓取失败: {}", e.getMessage(), e);
            throw new CrawlerException("股票数据抓取失败: " + e.getMessage(), e);
        }
    }
}
