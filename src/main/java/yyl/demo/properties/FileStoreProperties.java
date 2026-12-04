package yyl.demo.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

/**
 * 文件存储
 * @author YYL
 */
@Component
@ConfigurationProperties(prefix = "custom.file-store")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class FileStoreProperties {
    String directory = "/data/boot-web-demo/";
}