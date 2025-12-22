package com.ruoyi.demo.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.ruoyi.common.mybatis.core.domain.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 硬币信息对象 coin
 *
 * @author zcc
 * @date 2024-08-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("coin")
public class Coin extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 硬币名称
     */
    private String coinName;

    /**
     * 硬币代码
     */
    private String coinCode;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 同步状态
     */
    private Integer syncStatus;

    /**
     * 同步时间
     */
    private Date syncTime;

    /**
     * 同步来源
     */
    private String syncSource;

    /**
     * 删除标志
     */
    @TableLogic
    private Integer isDeleted;
}