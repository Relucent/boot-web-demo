package yyl.demo.model.vo;

import java.io.Serializable;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "功能权限节点_PermissionNodeVO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PermissionNodeVO implements Serializable {

    @Schema(description = "主键")
    String id;

    @Schema(description = "上级机构ID")
    String parentId;

    @Schema(description = "名称")
    String name;

    @Schema(description = "编码")
    String code;

    @Schema(description = "类别")
    Integer type;

    @Schema(description = "访问路径")
    String path;

    @Schema(description = "图标")
    String icon;

    @Schema(description = "备注")
    String remark;

    @Schema(description = "排序号")
    String ordinal;

    @Schema(description = "子节点")
    List<PermissionNodeVO> children;
}
