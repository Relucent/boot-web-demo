package yyl.demo.model.qo;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Schema(name = "机构查询条件(OrgQO)")
@Accessors(chain = true)
@Data
@SuppressWarnings("serial")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrganizationQO implements Serializable {

    @Schema(description = "名称")
    String name;

    @Schema(description = "上级机构ID")
    String parentId;
}
