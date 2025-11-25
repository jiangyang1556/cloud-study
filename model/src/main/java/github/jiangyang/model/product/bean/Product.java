package github.jiangyang.model.product.bean;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @ClassName Product
 * @Description TODO
 * @Author jiangyang1556
 * @Date 2025/11/25 19:03
 * @Version 1.0
 **/
@Data
public class Product {
    private Long id;
    private BigDecimal price;
    private String productName;
    private Integer num;
}
