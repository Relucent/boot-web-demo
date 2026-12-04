package yyl.demo.model.dto;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "新旧密码_PasswordDTO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PasswordDTO implements Serializable {

    @NotEmpty(message = "旧密码不能为空")
    @Schema(description = "旧密码")
    String oldPassword;

    @Schema(description = "新密码")
    @NotEmpty(message = "新密码不能为空")
    String newPassword;

    @Schema(description = "秘钥ID")
    String rsaId;
}
