package cn.ash.order.controller;
import java.math.BigDecimal;

import cn.ash.order.Order;
import cn.ash.order.properties.OrderProperties;
import cn.ash.order.service.OrderService;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author FengHengliang
 * @date 2025/7/30 21:47
 **/
@RestController
public class OrderController {
    @Resource
    private OrderService orderService;
    @Resource
    private OrderProperties orderProperties;
    @RequestMapping("getConfigValue")
    public String getConfigValue(){
        return "timeout="+orderProperties.getTimeout()
                + ",autoConfirm=" + orderProperties.getAutoConfirm()
                +",dbUrl="+orderProperties.getDbUrl();
    }
    @RequestMapping("/createOrder")
    public Order createOrder(@RequestParam("userId") Long userId, @RequestParam("productId") Long productId){
        Order order = orderService.CreateOrder(userId, productId);
        return order;
    }

}
