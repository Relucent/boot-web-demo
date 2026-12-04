package yyl.demo.model.ro;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "用户信息.UserRO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRO implements Serializable {

    @Schema(description = "主键")
    String id;

    @Schema(description = "机构ID")
    String organizationId;

    @Schema(description = "登录账号")
    String username;

    @Schema(description = "用户姓名")
    String realname;

    @Schema(description = "性别")
    String sex;

    @Schema(description = "电话")
    String phone;

    @Schema(description = "备注")
    String remark;

    @Schema(description = "是否可用")
    Integer enabled;
}
