package github.jiangyang.serviceorder.intercepter;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * @ClassName XTokenRequestInterceptor
 **/
@Component
public class XTokenRequestInterceptor implements RequestInterceptor {
    // 通过拦截器像请求头中插入一个Token
    @Override
    public void apply(RequestTemplate requestTemplate) {
        requestTemplate.header("X-Token", UUID.randomUUID().toString());
    }
}
