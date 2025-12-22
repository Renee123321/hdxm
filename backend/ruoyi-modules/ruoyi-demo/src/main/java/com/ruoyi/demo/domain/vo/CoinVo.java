package com.ruoyi.demo.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.demo.domain.entity.Coin;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 硬币信息视图对象 coin
 *
 * @author zcc
 * @date 2024-08-13
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = Coin.class)
public class CoinVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long id;

    /**
     * 硬币名称
     */
    @ExcelProperty(value = "硬币名称")
    private String coinName;

    /**
     * 硬币代码
     */
    @ExcelProperty(value = "硬币代码")
    private String coinCode;

    /**
     * 价格
     */
    @ExcelProperty(value = "价格")
    private BigDecimal price;

    /**
     * 同步状态
     */
    @ExcelProperty(value = "同步状态")
    private Integer syncStatus;

    /**
     * 同步时间
     */
    @ExcelProperty(value = "同步时间")
    private Date syncTime;

    /**
     * 同步来源
     */
    @ExcelProperty(value = "同步来源")
    private String syncSource;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 创建人
     */
    @ExcelProperty(value = "创建人")
    private String createBy;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    private Date updateTime;

    /**
     * 更新人
     */
    @ExcelProperty(value = "更新人")
    private String updateBy;
}