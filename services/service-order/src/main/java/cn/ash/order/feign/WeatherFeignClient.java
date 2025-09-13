package cn.ash.order.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author FengHengliang
 * @date 2025/8/2 20:12
 **/
@FeignClient(value = "weather-client",url = "https://restapi.amap.com")
public interface WeatherFeignClient {

    @GetMapping("/v3/weather/weatherInfo")
    String getWeather(@RequestParam("city") String city, @RequestParam("key") String key);
}
