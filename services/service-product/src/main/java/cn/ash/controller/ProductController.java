package cn.ash.controller;

import cn.ash.product.Product;
import cn.ash.service.ProductService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author FengHengliang
 * @date 2025/7/30 17:20
 **/
@RestController
public class ProductController {
    /**
     * 查询商品
     * @author FengHengliang
     * @date 2025/7/30 17:20 
     * @return java.lang.String
     */
    @Resource
    private ProductService productService;
    @GetMapping("/product/{id}")
    public Product getProduct(@PathVariable("id")Long id, HttpServletRequest request) {
        System.out.println("开始调用");
        String xToken = request.getHeader("X-Token");
        System.out.println("xToken:"+xToken);
        Product productById = productService.getProductById(id);
        return productById;
    }
}
