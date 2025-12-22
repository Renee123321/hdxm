package com.ruoyi.demo.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.mybatis.core.domain.BaseEntity;
import com.ruoyi.demo.domain.entity.Coin;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 硬币信息业务对象 coin
 *
 * @author zcc
 * @date 2024-08-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = Coin.class)
public class CoinBo extends BaseEntity {

    /**
     * 主键
     */
    @NotNull(message = "主键不能为空", groups = {EditGroup.class})
    private Long id;

    /**
     * 硬币名称
     */
    @NotBlank(message = "硬币名称不能为空", groups = {AddGroup.class, EditGroup.class})
    private String coinName;

    /**
     * 硬币代码
     */
    @NotBlank(message = "硬币代码不能为空", groups = {AddGroup.class, EditGroup.class})
    private String coinCode;

    /**
     * 价格
     */
    @NotNull(message = "价格不能为空", groups = {AddGroup.class, EditGroup.class})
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
}