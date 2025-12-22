package com.ruoyi.wms.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.wms.domain.bo.DemoBo;
import com.ruoyi.wms.service.DemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/wms/demo")
public class DemoController {
    
    @Autowired
    private DemoService demoService;
    
    @SaIgnore
    @PostMapping("/testbody")
    public R<String> testBody(@RequestBody DemoBo requestBody)
    {
        String result = demoService.processUserInfo(requestBody);
        return R.ok(result);
    }
}

