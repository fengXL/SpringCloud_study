package cn.ash.order.service.impl;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import cn.ash.order.Order;
import cn.ash.order.feign.ProductFeignClient;
import cn.ash.order.service.OrderService;
import cn.ash.product.Product;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * @author FengHengliang
 * @date 2025/7/30 21:49
 **/
@Service
@Slf4j
public class OrderServiceImpl implements OrderService {
    @Resource
    private DiscoveryClient discoveryClient;
    @Resource
    private RestTemplate restTemplate;
    @Resource
    LoadBalancerClient loadBalancerClient;
    @Resource
    private ProductFeignClient productFeignClient;
    @Override
    @SentinelResource(value = "createOrder", blockHandler = "createOrderFallback")
    public Order CreateOrder(Long userId, Long productId) {
        Product product = productFeignClient.getProduct(productId);
        Order order = new Order();
        order.setId(1L);
        order.setTotalAmount(product.getPrice().multiply(new BigDecimal(product.getNum())));
        order.setUserId(userId);
        order.setNickName("冯小亮");
        order.setAddress("广州");
        order.setProductList(Arrays.asList( product));
        return order;
    }

    private Product getProductFromRemote(Long productId) {
        // 获取商品服务所在的所有机器的ip+port
        List<ServiceInstance> instances = discoveryClient.getInstances("service-product");
        // 获取其中第一个机器
        ServiceInstance instance = instances.get(0);
        // 远程url
        String url ="http://"+instance.getHost()+":"+instance.getPort()+"/product/"+productId;
        log.info("远程请求:{}",url);
        Product product = restTemplate.getForObject(url, Product.class);
        return product;

    }
    /**
     * 使用负载均衡
     * @param productId
     * @return
     */
    private Product getProductFromRemoteWithLoadBalance(Long productId) {
        ServiceInstance choose = loadBalancerClient.choose("service-product");
        // 远程url
        String url ="http://"+choose.getHost()+":"+choose.getPort()+"/product/"+productId;
        log.info("远程请求:{}",url);
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }

    /**
     * 基于注解的负载均衡
     * @param productId
     * @return
     */
    private Product getProductFromRemoteWithLoadBalanceAnnotation(Long productId) {
        String url = "http://service-product/product/"+productId;
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }
    // 兜底回调
    public Order createOrderFallback(Long userId, Long productId, BlockException e){
        Order order = new Order();
        order.setId(0L);
        order.setTotalAmount(new BigDecimal("0"));
        order.setUserId(userId);
        order.setNickName("未知用户");
        order.setAddress("异常信息"+e.getClass());
        return order;
    }

}
