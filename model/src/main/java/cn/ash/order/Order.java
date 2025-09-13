package cn.ash.order;

import cn.ash.product.Product;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class Order {
    private Long id;
    private BigDecimal totalAmount;
    private Long userId;
    private String nickName;
    private String address;
    // 这里暂时用Object类型代替Product类型，后面会给出解决方法
    private List<Product> productList;
}