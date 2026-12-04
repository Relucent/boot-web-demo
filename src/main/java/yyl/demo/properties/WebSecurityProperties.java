package yyl.demo.properties;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@ConfigurationProperties(prefix = "custom.security.web-security")
@Component
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class WebSecurityProperties {

    /** 不需要进行身份认证直接可以访问的URL */
    String[] permitAllUrls = {};

    /** 需要进行身份认证才能访问的URL */
    String[] authenticatedUrls = { "/rest/**" };

    /** 端点URL（不需要进行身份认证） */
    String[] endpointUrls = {
            // 监控
            "/actuator/**",
            // 网关 Swagger（springdoc 3 使用 /v3/api-docs 与 /swagger-ui）
            "/v3/api-docs/**", "/swagger-ui/**", //
            // 网站图标
            "/favicon.ico", //
            // 静态资源
            "/", "/index.html", "/__/**", "/views/**"//
    };

    /** 用户访问令牌有效期 （默认1天） */
    Duration accessTokenTtl = Duration.parse("P1D");
    /** 用户访问令牌最长空闲时间 （默认1小时） */
    Duration accessTokenMaxIdleTime = Duration.parse("PT10H");
}
