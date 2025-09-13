package cn.ash.order.feign.fallback;
import java.math.BigDecimal;

import cn.ash.order.feign.ProductFeignClient;
import cn.ash.product.Product;
import org.springframework.stereotype.Component;

/**
 * @author FengHengliang
 * @date 2025/8/3 20:02
 **/
@Component
public class ProductFeignClientFallback implements ProductFeignClient {
    @Override
    public Product getProduct(Long id) {
        Product product = new Product();
        product.setId(0L);
        product.setPrice(new BigDecimal("0"));
        product.setProductName("没有商品");
        product.setNum(0);

        return product;
    }
}
