package yyl.demo.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

/**
 * 自定义属性
 */
@ConfigurationProperties(prefix = "custom.project")
@Component
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProjectProperties {
    /** 项目版本号 */
    String version = "0.0.0";
}
