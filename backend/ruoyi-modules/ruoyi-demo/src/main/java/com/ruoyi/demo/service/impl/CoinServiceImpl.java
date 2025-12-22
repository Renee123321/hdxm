package com.ruoyi.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.core.utils.MapstructUtils;
import com.ruoyi.common.core.utils.StringUtils;
import com.ruoyi.common.mybatis.core.page.PageQuery;
import com.ruoyi.common.mybatis.core.page.TableDataInfo;
import com.ruoyi.demo.domain.entity.Coin;
import com.ruoyi.demo.domain.bo.CoinBo;
import com.ruoyi.demo.domain.vo.CoinVo;
import com.ruoyi.demo.mapper.CoinMapper;
import com.ruoyi.demo.service.ICoinService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 硬币信息Service业务层处理
 *
 * @author zcc
 * @date 2024-08-13
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CoinServiceImpl extends ServiceImpl<CoinMapper, Coin> implements ICoinService {

    private final CoinMapper baseMapper;

    @Override
    public CoinVo queryById(Long id) {
        return baseMapper.selectVoById(id);
    }

    @Override
    public TableDataInfo<CoinVo> queryPageList(CoinBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Coin> lqw = buildQueryWrapper(bo);
        Page<CoinVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<CoinVo> queryList(CoinBo bo) {
        return baseMapper.selectVoList(buildQueryWrapper(bo));
    }

    private LambdaQueryWrapper<Coin> buildQueryWrapper(CoinBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Coin> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getCoinName()), Coin::getCoinName, bo.getCoinName());
        lqw.eq(StringUtils.isNotBlank(bo.getCoinCode()), Coin::getCoinCode, bo.getCoinCode());
        lqw.eq(bo.getSyncStatus() != null, Coin::getSyncStatus, bo.getSyncStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getSyncSource()), Coin::getSyncSource, bo.getSyncSource());
        lqw.between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
            Coin::getCreateTime, params.get("beginCreateTime"), params.get("endCreateTime"));
        return lqw;
    }

    @Override
    public Boolean insertByBo(CoinBo bo) {
        Coin add = MapstructUtils.convert(bo, Coin.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    @Override
    public Boolean updateByBo(CoinBo bo) {
        Coin update = MapstructUtils.convert(bo, Coin.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(Coin entity) {
        //TODO 做一些数据校验,如唯一约束
    }

    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
            // TODO 做一些业务校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public Boolean saveBatch(List<Coin> coins) {
        return super.saveBatch(coins);
    }

    @Override
    public Integer syncFromDify() {
        try {
            log.info("开始从Dify同步硬币数据");
            // TODO: 实现从Dify同步硬币数据的逻辑
            // 这里只是模拟同步过程
            List<Coin> coins = new java.util.ArrayList<>();
            // 假设从Dify获取了一些硬币数据
            // coins = difyApiService.getCoinData();
            
            if (coins != null && !coins.isEmpty()) {
                // 批量保存到数据库
                this.saveBatch(coins);
                log.info("从Dify同步硬币数据成功，共同步{}条记录", coins.size());
                return coins.size();
            } else {
                log.info("从Dify同步硬币数据成功，没有新数据");
                return 0;
            }
        } catch (Exception e) {
            log.error("从Dify同步硬币数据失败", e);
            throw new RuntimeException("从Dify同步硬币数据失败", e);
        }
    }
}