package github.jiangyang.serviceorder.config;

import feign.Logger;
import feign.Retryer;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class ProductServiceConfig {
    @LoadBalanced
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

//    @Bean
//    public Retryer retryer() {
//        // this(100L, TimeUnit.SECONDS.toMillis(1L), 5);
//        return new Retryer.Default();
//    }

     @Bean
    public Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }
}
