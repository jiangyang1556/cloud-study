package github.jiangyang.serviceproduct.controller;

import github.jiangyang.model.product.bean.Product;
import github.jiangyang.serviceproduct.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.TimeUnit;


@RestController
public class ProductController {


    @Autowired
    private ProductService productService;
    @GetMapping("/product/{id}")
    public Product selectProductById(@PathVariable("id") Long productId, HttpServletRequest request) throws InterruptedException {
        String header = request.getHeader("X-Token");
        System.out.println("x-token: " + header);
        Product product = productService.selectProductById(productId);
//        TimeUnit.SECONDS.sleep(60);
        return product;
    }
}
