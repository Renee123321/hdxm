package com.hdxm.stockcrawler.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

public class Stock {
    @NotBlank(message = "股票代码不能为空")
    @JsonProperty("代码")
    private String code;

    @NotBlank(message = "货币符号不能为空")
    @JsonProperty("货币符号")
    private String currencySymbol;

    @NotBlank(message = "货币名称不能为空")
    @JsonProperty("货币名称")
    private String currencyName;

    @NotNull(message = "美元价格不能为空")
    @JsonProperty("美元价格")
    private BigDecimal dollarPrice;

    public Stock() {}

    public Stock(String code, String currencySymbol, String currencyName, BigDecimal dollarPrice) {
        this.code = code;
        this.currencySymbol = currencySymbol;
        this.currencyName = currencyName;
        this.dollarPrice = dollarPrice;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCurrencySymbol() {
        return currencySymbol;
    }

    public void setCurrencySymbol(String currencySymbol) {
        this.currencySymbol = currencySymbol;
    }

    public String getCurrencyName() {
        return currencyName;
    }

    public void setCurrencyName(String currencyName) {
        this.currencyName = currencyName;
    }

    public BigDecimal getDollarPrice() {
        return dollarPrice;
    }

    public void setDollarPrice(BigDecimal dollarPrice) {
        this.dollarPrice = dollarPrice;
    }

    @Override
    public String toString() {
        return "Stock{" +
                "code='" + code + '\'' +
                ", currencySymbol='" + currencySymbol + '\'' +
                ", currencyName='" + currencyName + '\'' +
                ", dollarPrice=" + dollarPrice +
                '}';
    }
}
