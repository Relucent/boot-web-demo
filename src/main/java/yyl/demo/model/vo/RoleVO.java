package yyl.demo.model.vo;

import java.io.Serializable;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "角色信息_RoleVO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleVO implements Serializable {

    @Schema(description = "主键")
    String id;

    @Schema(description = "编码")
    String code;

    @Schema(description = "名称")
    String name;

    @Schema(description = "备注")
    String remark;

    @Schema(description = "关联权限")
    List<String> permissionIds;
}
