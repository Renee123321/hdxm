# 美股数据抓取后端服务

## 项目概述

这是一个基于 Java Spring Boot 的美股数据抓取后端服务，实现了定时抓取股票数据、数据审核和 REST API 接口功能。

## 功能特性

1. **定时数据抓取**：使用 Quartz 定时任务框架，每分钟自动抓取美股数据
2. **网页抓取**：使用 Jsoup 库进行网页内容解析
3. **数据审核**：对抓取的数据进行有效性验证
4. **REST API**：提供 JSON 格式的股票数据接口
5. **异常处理**：全局异常处理机制，确保服务稳定性

## 技术栈

- Java 11
- Spring Boot 2.7.15
- Quartz（定时任务）
- Jsoup（网页抓取）
- Maven（项目管理）

## 项目结构

```
├── src/main/java/com/hdxm/stockcrawler/
│   ├── StockCrawlerApplication.java    # 应用主类
│   ├── controller/                     # 控制器层
│   │   └── StockController.java        # 股票数据 API 控制器
│   ├── exception/                      # 异常处理
│   │   ├── GlobalExceptionHandler.java # 全局异常处理器
│   │   ├── CrawlerException.java       # 爬虫异常
│   │   └── AuditException.java         # 审核异常
│   ├── model/                          # 数据模型
│   │   └── Stock.java                  # 股票数据模型
│   └── service/                        # 服务层
│       ├── CrawlerService.java         # 爬虫服务
│       ├── AuditService.java           # 审核服务
│       └── ScheduledTaskService.java   # 定时任务服务
├── src/main/resources/
│   └── application.properties          # 应用配置文件
└── pom.xml                             # Maven 配置文件
```

## API 接口

### 获取美股数据

```
GET http://localhost:8080/api/stocks/us
```

#### 响应示例

```json
[
  {
    "代码": "AAPL",
    "货币符号": "$",
    "货币名称": "USD",
    "美元价格": 175.50
  },
  {
    "代码": "MSFT",
    "货币符号": "$",
    "货币名称": "USD",
    "美元价格": 378.25
  }
]
```

## 配置说明

在 `application.properties` 文件中可以配置以下参数：

- `server.port`: 服务器端口（默认 8080）
- `server.servlet.context-path`: API 上下文路径（默认 /api）
- `stock.crawler.target-url`: 股票数据抓取目标 URL
- `stock.crawler.max-stocks`: 最多抓取的股票数量（默认 10）

## 开发说明

### 修改目标网站

在 `CrawlerService.java` 类中修改 `TARGET_URL` 常量和 CSS 选择器，以匹配实际的股票数据网站。

### 调整定时任务频率

在 `ScheduledTaskService.java` 类中修改 Cron 表达式，调整定时任务的执行频率。

## 启动服务

```bash
mvn spring-boot:run
```

## 构建项目

```bash
mvn clean install -DskipTests
```

## 注意事项

1. 本项目默认使用模拟 URL (`https://example.com/us-stocks`)，实际使用时需要替换为真实的股票数据网站
2. 需要根据实际网站的 HTML 结构调整 CSS 选择器
3. 定时任务每分钟执行一次，可根据实际需求调整频率
