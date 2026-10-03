package yyl.demo.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

/**
 * 文件存储
 * @author YYL
 */
@ConfigurationProperties(prefix = "custom.file-store")
@Component
@Data
public class FileStoreProperties {
    private String directory = "/data/boot-web-demo/";
}