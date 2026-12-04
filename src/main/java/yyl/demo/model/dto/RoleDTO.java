package yyl.demo.model.dto;

import java.io.Serializable;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import yyl.demo.common.validation.Valids;

@Schema(name = "角色_RoleDTO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleDTO implements Serializable {

    @NotEmpty(message = "ID不能为空", groups = Valids.Update.class)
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
