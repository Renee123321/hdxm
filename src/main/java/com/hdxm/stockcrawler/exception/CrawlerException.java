package com.hdxm.stockcrawler.exception;

public class CrawlerException extends RuntimeException {
    public CrawlerException(String message) {
        super(message);
    }

    public CrawlerException(String message, Throwable cause) {
        super(message, cause);
    }
}
