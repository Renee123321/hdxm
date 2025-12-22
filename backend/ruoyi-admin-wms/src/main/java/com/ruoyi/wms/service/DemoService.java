package com.ruoyi.wms.service;

import com.ruoyi.wms.domain.bo.DemoBo;
import org.springframework.stereotype.Service;


@Service
public class DemoService {

    public String processUserInfo(DemoBo demoBo) {
        String userName = demoBo.getName();
        Integer userAge = demoBo.getAge();

        String userType = getUserTypeByAge(userAge);
        String greeting = generateGreeting(userName);

        return greeting + "，您是" + userType + "，明年将年满" + (userAge != null ? userAge + 1 : "未知") + "岁。";
    }


    public String generateGreeting(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "您好，访客";
        }
        return "亲爱的" + name;
    }

    public String getUserTypeByAge(Integer age) {
        if (age == null) {
            return "年龄未知的用户";
        }

        if (age < 18) {
            return "未成年用户";
        } else if (age < 60) {
            return "成年用户";
        } else {
            return "老年用户";
        }
    }
}
