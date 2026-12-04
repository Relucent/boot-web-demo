package yyl.demo.model.ro;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "角色信息_RoleRO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleRO implements Serializable {

    @Schema(description = "主键")
    String id;
    @Schema(description = "编码")
    String code;
    @Schema(description = "名称")
    String name;
    @Schema(description = "备注")
    String remark;
}
