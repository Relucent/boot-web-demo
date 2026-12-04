package yyl.demo.model.vo;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "RSA加密秘钥_RsaPublicKeyVO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RsaPublicKeyVO implements Serializable {

    @Schema(description = "秘钥ID")
    String rsaId;

    @Schema(description = "公钥串")
    String publicKey;
}