package com.hdxm.stockcrawler.service;

import com.hdxm.stockcrawler.model.Stock;
import org.quartz.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Configuration
@Service
public class ScheduledTaskService {
    private static final Logger logger = LoggerFactory.getLogger(ScheduledTaskService.class);
    private final List<Stock> latestStockData = new CopyOnWriteArrayList<>();

    @Autowired
    private Scheduler scheduler;

    @Autowired
    private CrawlerService crawlerService;

    @Autowired
    private AuditService auditService;

    @PostConstruct
    public void scheduleTask() throws SchedulerException {
        JobDetail job = JobBuilder.newJob(StockCrawlJob.class)
                .withIdentity("stockCrawlJob", "crawlerGroup")
                .build();

        Trigger trigger = TriggerBuilder.newTrigger()
                .withIdentity("stockCrawlTrigger", "crawlerGroup")
                .withSchedule(CronScheduleBuilder.cronSchedule("0 * * * * ?")) // 每分钟执行一次
                .build();

        scheduler.scheduleJob(job, trigger);
        logger.info("定时股票抓取任务已配置完成");
    }

    public List<Stock> getLatestStockData() {
        return latestStockData;
    }

    public class StockCrawlJob extends QuartzJobBean {
        @Override
        protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
            logger.info("开始执行定时股票数据抓取任务...");
            try {
                List<Stock> rawData = crawlerService.crawlStockData();
                List<Stock> validData = auditService.auditStockData(rawData);

                latestStockData.clear();
                latestStockData.addAll(validData);

                logger.info("定时任务执行完成，更新了 {} 条有效股票数据", validData.size());
            } catch (Exception e) {
                logger.error("定时股票数据抓取任务执行失败: {}", e.getMessage(), e);
                throw new JobExecutionException("定时任务执行失败", e, false);
            }
        }
    }
}
