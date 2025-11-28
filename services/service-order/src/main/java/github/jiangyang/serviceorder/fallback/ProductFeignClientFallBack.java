package github.jiangyang.serviceorder.fallback;

import github.jiangyang.model.product.bean.Product;
import github.jiangyang.serviceorder.remote.ProductFeignClient;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * @ClassName ProductFeignClientFallBack
 * @Description 兜里回调方法
 * @Author jiangyang1556
 * @Date 2025/11/28 22:32
 * @Version 1.0
 **/
@Component
public class ProductFeignClientFallBack implements ProductFeignClient {
    @Override
    public Product getProductById(Long id) {
        System.out.println("---兜里回调---");
        Product product = new Product();
        product.setId(id);
        product.setNum(0);
        product.setProductName("未知商品");
        product.setPrice(BigDecimal.ZERO);
        return product;
    }
}
