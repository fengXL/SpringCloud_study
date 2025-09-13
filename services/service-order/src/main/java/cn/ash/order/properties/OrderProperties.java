package cn.ash.order.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author FengHengliang
 * @date 2025/8/1 22:38
 **/
@Component
@ConfigurationProperties(prefix = "order")
@Data
public class OrderProperties {

    private String timeout;

    private String autoConfirm;

    private String dbUrl;
}
