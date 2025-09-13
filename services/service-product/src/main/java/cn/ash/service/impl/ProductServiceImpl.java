package cn.ash.service.impl;
import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;

import cn.ash.product.Product;
import cn.ash.service.ProductService;
import org.springframework.stereotype.Service;

/**
 * @author FengHengliang
 * @date 2025/7/30 19:51
 **/
@Service
public class ProductServiceImpl implements ProductService {
    @Override
    public Product getProductById(Long id) {
        System.out.println("开始调用");
        Product product = new Product();
        product.setId(id);
        product.setPrice(new BigDecimal("99"));
        product.setProductName("苹果"+id);
        product.setNum(2);
//        try {
//            TimeUnit.SECONDS.sleep(100);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
        return product;

    }
}
