package yyl.demo.model.ro;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "许可信息_PermissionRO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PermissionRO implements Serializable {

    @Schema(description = "主键")
    String id;

    @Schema(description = "上级ID")
    String parentId;

    @Schema(description = "上级名称")
    String parentName;

    @Schema(description = "类别")
    Integer type;

    @Schema(description = "名称")
    String name;

    @Schema(description = "编码")
    String code;

    @Schema(description = "访问路径")
    String path;

    @Schema(description = "图标")
    String icon;

    @Schema(description = "备注")
    String remark;

    @Schema(description = "排序号")
    String ordinal;
}
