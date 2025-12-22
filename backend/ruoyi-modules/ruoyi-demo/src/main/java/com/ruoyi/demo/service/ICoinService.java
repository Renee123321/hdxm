package com.ruoyi.demo.service;

import com.ruoyi.common.mybatis.core.page.PageQuery;
import com.ruoyi.common.mybatis.core.page.TableDataInfo;
import com.ruoyi.demo.domain.entity.Coin;
import com.ruoyi.demo.domain.bo.CoinBo;
import com.ruoyi.demo.domain.vo.CoinVo;

import java.util.Collection;
import java.util.List;

/**
 * 硬币信息Service接口
 *
 * @author zcc
 * @date 2024-08-13
 */
public interface ICoinService {

    /**
     * 查询单个
     *
     * @return
     */
    CoinVo queryById(Long id);

    /**
     * 查询列表
     */
    TableDataInfo<CoinVo> queryPageList(CoinBo bo, PageQuery pageQuery);

    /**
     * 查询列表
     */
    List<CoinVo> queryList(CoinBo bo);

    /**
     * 根据新增业务对象插入硬币信息
     *
     * @param bo 硬币信息新增业务对象
     * @return
     */
    Boolean insertByBo(CoinBo bo);

    /**
     * 根据更新业务对象更新硬币信息
     *
     * @param bo 硬币信息更新业务对象
     * @return
     */
    Boolean updateByBo(CoinBo bo);

    /**
     * 批量删除
     *
     * @param ids 主键集合
     * @return
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 批量保存硬币信息
     *
     * @param coins 硬币信息列表
     * @return
     */
    Boolean saveBatch(List<Coin> coins);

    /**
     * 从外部同步硬币数据
     *
     * @return 同步成功的数量
     */
    Integer syncFromDify();
}