package github.jiangyang.serviceorder.remote;

import github.jiangyang.model.product.bean.Product;
import github.jiangyang.serviceorder.fallback.ProductFeignClientFallBack;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * @ClassName ProductFeignClient
 * @Description 远程调用客户端
 * @Author jiangyang1556
 * @Date 2025/11/27 22:13
 * @Version 1.0
 **/
@FeignClient(value = "service-product", fallback = ProductFeignClientFallBack.class)
public interface ProductFeignClient {
    @GetMapping("/product/{id}")
    Product getProductById(@PathVariable("id") Long id);
}
