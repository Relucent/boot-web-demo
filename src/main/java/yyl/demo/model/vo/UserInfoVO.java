package yyl.demo.model.vo;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "用户信息_UserInfoVO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserInfoVO implements Serializable {

    @Schema(description = "用户ID")
    String id;

    @Schema(description = "用户名")
    String username;

    @Schema(description = "真实姓名")
    String realname;
}
