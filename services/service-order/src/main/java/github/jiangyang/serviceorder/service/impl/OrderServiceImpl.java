package github.jiangyang.serviceorder.service.impl;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import github.jiangyang.model.order.bean.Order;
import github.jiangyang.model.product.bean.Product;
import github.jiangyang.serviceorder.remote.ProductFeignClient;
import github.jiangyang.serviceorder.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {

    @Autowired
    private LoadBalancerClient loadBalancerClient;
    @Autowired
    private DiscoveryClient discoveryClient;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private ProductFeignClient productFeignClient;

    @Override
    public Order createOrder(Long productId, Long userId) {
        // Bean注入实现负载均衡的远程调用
//        Product product = getProductFromRemoteWithLoadBalance(productId);
        // 注解实现负载均衡的远程调用
//        Product product = getProductFromRemoteWithLoadBalanceAndAnnotation(productId);
        // OpenFeign远程调用
        Product product = productFeignClient.getProductById(productId);

        Order order = new Order();
        order.setId(1L);
        order.setTotalAmount(product.getPrice());
        order.setUserId(userId);
        order.setNickName("zhangsan");
        order.setAddress("shenyang");
        // 远程服务调用 获取商品信息
        order.setProductList(Arrays.asList(product));
        return order;
    }
    public Product getProductFromRemoteWithLoadBalanceAndAnnotation(Long productId) {
        String url = "http://service-product/product/" + productId;
        // 发起远程过程调用
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }
    public Product getProductFromRemoteWithLoadBalance(Long productId) {
        ServiceInstance serviceInstance = loadBalancerClient.choose("service-product");
        String host = serviceInstance.getHost();
        String port = String.valueOf(serviceInstance.getPort());
        String url = "http://" + host + ":" + port + "/product/" + productId;
        log.info("远程调用：{}", url);
        // 发起远程过程调用
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }
    public Product getProductFromRemote(Long productId) {
        // 从注册中心中获取服务ID和端口
        List<ServiceInstance> instances = discoveryClient.getInstances("service-product");
        ServiceInstance serviceInstance = instances.get(0);
        String host = serviceInstance.getHost();
        String port = String.valueOf(serviceInstance.getPort());
        String url = "http://" + host + ":" + port + "/product/" + productId;
        // 发起远程过程调用
        Product product = restTemplate.getForObject(url, Product.class);
        return product;
    }
}
