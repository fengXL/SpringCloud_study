package cn.ash.order.controller;

import cn.ash.order.feign.WeatherFeignClient;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author FengHengliang
 * @date 2025/8/2 20:14
 **/
@RestController
public class WeatherController {
    @Resource
    WeatherFeignClient weatherFeignClient;
    @RequestMapping("/getWeather")
    public String getWeather()
    {
        return weatherFeignClient.getWeather("441284","153ffe8b1830a5ccdb0bca015a520a50");
    }
}
