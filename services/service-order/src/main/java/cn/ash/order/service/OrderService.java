package cn.ash.order.service;

import cn.ash.order.Order;

/**
 * @author FengHengliang
 * @date 2025/7/30 21:48
 **/
public interface OrderService {
    Order CreateOrder(Long userId, Long productId);
}
