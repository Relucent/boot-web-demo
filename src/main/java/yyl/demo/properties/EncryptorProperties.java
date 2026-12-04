package yyl.demo.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@ConfigurationProperties(prefix = "custom.encryptor")
@Component
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EncryptorProperties {
	String password;
	Boolean banner;
}
