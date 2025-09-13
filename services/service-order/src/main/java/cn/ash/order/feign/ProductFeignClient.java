package cn.ash.order.feign;

import cn.ash.order.feign.fallback.ProductFeignClientFallback;
import cn.ash.product.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * @author FengHengliang
 * @date 2025/8/2 12:02
 **/
@FeignClient(value = "service-product",fallback = ProductFeignClientFallback.class)
public interface ProductFeignClient {
    @GetMapping("/product/{id}")
    Product getProduct(@PathVariable("id")Long id);
}
