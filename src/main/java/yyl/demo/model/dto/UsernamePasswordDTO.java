package yyl.demo.model.dto;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "认证令牌(用户名，密码)_UsernamePasswordDTO")
@Data
@SuppressWarnings("serial")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UsernamePasswordDTO implements Serializable {

    @Schema(description = "用户名")
    @NotEmpty(message = "用户名不能为空")
    String username;

    @Schema(description = "密码")
    @NotEmpty(message = "密码不能为空")
    String password;

    @Schema(description = "秘钥ID")
    String rsaId;
}
