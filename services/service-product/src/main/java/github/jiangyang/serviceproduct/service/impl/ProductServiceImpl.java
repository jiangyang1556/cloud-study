package github.jiangyang.serviceproduct.service.impl;
import java.math.BigDecimal;

import github.jiangyang.model.product.bean.Product;
import github.jiangyang.serviceproduct.service.ProductService;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {
    @Override
    public Product selectProductById(Long productId) {
        Product product = new Product();
        product.setId(productId);
        product.setPrice(new BigDecimal("0"));
        product.setProductName("苹果-"+productId);
        product.setNum(0);
        return product;
    }
}
