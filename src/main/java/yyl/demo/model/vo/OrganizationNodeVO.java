package yyl.demo.model.vo;

import java.io.Serializable;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "机构节点_OrganizationNodeVO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrganizationNodeVO implements Serializable {

    @Schema(description = "机构ID")
    String id;

    @Schema(description = "上级机构ID")
    String parentId;

    @Schema(description = "名称")
    String name;

    @Schema(description = "备注")
    String remark;

    @Schema(description = "排序号")
    Integer ordinal;

    @Schema(description = "子节点")
    List<OrganizationNodeVO> children;
}
