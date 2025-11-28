package github.jiangyang.serviceorder.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @ClassName OrderProperties
 * @Description Nacos配置中心无感刷新
 * @Author jiangyang1556
 * @Date 2025/11/26 20:31
 * @Version 1.0
 **/
@Component
@ConfigurationProperties("order")
@Data
public class OrderProperties {
    private String timeOut;

    private String autoConfirm;

}
