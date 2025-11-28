package github.jiangyang.serviceorder.intercepter;

import feign.InvocationContext;
import feign.ResponseInterceptor;
import org.springframework.stereotype.Component;

/**
 * @ClassName XResultInterceptor
 * @Description 响应拦截器
 * @Author jiangyang1556
 * @Date 2025/11/28 22:20
 * @Version 1.0
 **/

@Component
public class XResponseInterceptor implements ResponseInterceptor {
    @Override
    public Object intercept(InvocationContext ctx, Chain chain) throws Exception {
        System.out.println("Before: " + ctx);

        Object result = chain.next(ctx);

        System.out.println("After: " + result);

        return result; // 你可以改写返回值
    }
}
