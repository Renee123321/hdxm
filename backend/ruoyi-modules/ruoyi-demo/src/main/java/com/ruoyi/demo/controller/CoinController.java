package com.ruoyi.demo.controller;

import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.log.annotation.Log;
import com.ruoyi.common.log.enums.BusinessType;
import com.ruoyi.common.web.core.BaseController;
import com.ruoyi.demo.domain.entity.Coin;
import com.ruoyi.demo.domain.bo.CoinBo;
import com.ruoyi.demo.domain.vo.CoinVo;
import com.ruoyi.demo.service.ICoinService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 硬币信息Controller
 *
 * @author zcc
 * @date 2024-08-13
 */
@Slf4j
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/coins")
public class CoinController extends BaseController {

    private final ICoinService coinService;

    /**
     * 从外部同步硬币数据
     */
    @Log(title = "硬币信息", businessType = BusinessType.OTHER)
    @GetMapping("/sync")
    public R<Integer> sync() {
        try {
            log.info("开始同步硬币数据");
            Integer count = coinService.syncFromDify();
            log.info("同步硬币数据完成，共同步{}条记录", count);
            return R.ok(count);
        } catch (Exception e) {
            log.error("同步硬币数据失败", e);
            return R.fail("同步硬币数据失败：" + e.getMessage());
        }
    }

    /**
     * 批量新增硬币信息
     */
    @Log(title = "硬币信息", businessType = BusinessType.INSERT)
    @PostMapping("/postDifyApi")
    public R<Void> postDifyApi(@RequestBody List<Coin> coins) {
        try {
            log.info("开始批量保存硬币数据，共{}条记录", coins.size());
            coinService.saveBatch(coins);
            log.info("批量保存硬币数据完成");
            return R.ok();
        } catch (Exception e) {
            log.error("批量保存硬币数据失败", e);
            return R.fail("批量保存硬币数据失败：" + e.getMessage());
        }
    }

    /**
     * 查询硬币信息列表
     */
    @GetMapping("/list")
    public R<List<CoinVo>> list(CoinBo bo) {
        List<CoinVo> list = coinService.queryList(bo);
        return R.ok(list);
    }

    /**
     * 获取硬币信息详细信息
     *
     * @param id 主键
     */
    @GetMapping("/{id}")
    public R<CoinVo> getInfo(@NotNull(message = "主键不能为空")
                             @PathVariable Long id) {
        return R.ok(coinService.queryById(id));
    }

    /**
     * 新增硬币信息
     */
    @Log(title = "硬币信息", businessType = BusinessType.INSERT)
    @PostMapping
    public R<Void> add(@Validated CoinBo bo) {
        return toAjax(coinService.insertByBo(bo) ? 1 : 0);
    }

    /**
     * 修改硬币信息
     */
    @Log(title = "硬币信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public R<Void> edit(@Validated CoinBo bo) {
        return toAjax(coinService.updateByBo(bo) ? 1 : 0);
    }

    /**
     * 删除硬币信息
     *
     * @param id 主键
     */
    @Log(title = "硬币信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public R<Void> remove(@NotNull(message = "主键不能为空")
                         @PathVariable Long id) {
        return toAjax(coinService.deleteWithValidByIds(List.of(id), true) ? 1 : 0);
    }
}