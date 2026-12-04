package yyl.demo.model.dto;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "机构_OrganizationDTO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrganizationDTO implements Serializable {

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
}
