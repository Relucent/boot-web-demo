package yyl.demo.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@ConfigurationProperties(prefix = "custom.encryptor")
@Component
@Data
public class EncryptorProperties {
    private String password;
    private Boolean banner;
}
