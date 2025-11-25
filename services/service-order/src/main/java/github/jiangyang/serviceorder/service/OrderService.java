package github.jiangyang.serviceorder.service;


import github.jiangyang.model.order.bean.Order;

public interface OrderService {
    Order createOrder(Long productId, Long userId);
}
