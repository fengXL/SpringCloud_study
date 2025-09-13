package cn.ash.order.interceptor;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;

/**
 * @author FengHengliang
 * @date 2025/8/3 17:07
 **/
@Component
public class XTokenRequestInterceptor implements RequestInterceptor {
    @Override
    public void apply(RequestTemplate requestTemplate) {
        System.out.println("=========XTokenRequestInterceptor");
        requestTemplate.header("X-Token", "123456");
    }
}
