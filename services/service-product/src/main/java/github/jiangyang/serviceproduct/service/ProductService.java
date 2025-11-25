package github.jiangyang.serviceproduct.service;


import github.jiangyang.model.product.bean.Product;

public interface ProductService {
    Product selectProductById(Long productId);
}
