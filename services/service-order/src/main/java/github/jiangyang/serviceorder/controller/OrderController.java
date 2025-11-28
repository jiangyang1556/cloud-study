package github.jiangyang.serviceorder.controller;

import github.jiangyang.model.order.bean.Order;
import github.jiangyang.serviceorder.config.OrderProperties;
import github.jiangyang.serviceorder.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//@RefreshScope
@RestController
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderProperties orderProperties;
//    @Value("${order.auto-confirm}")
//    private String autoConfirm;
//    @Value("${order.timeout}")
//    private String timeOut;
    @GetMapping("/config")
    public String findConfig() {
        return orderProperties.getAutoConfirm() + " -- " + orderProperties.getTimeOut();
    }
    @GetMapping("/create")
    public Order createOrder(@RequestParam("userId") Long userId,
                             @RequestParam("productId") Long productId) {
        Order order = orderService.createOrder(productId, userId);
        return order;

    }
}
