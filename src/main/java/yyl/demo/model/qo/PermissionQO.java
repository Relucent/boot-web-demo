package yyl.demo.model.qo;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Schema(name = "功能权限查询条件_PermissionQO")
@Accessors(chain = true)
@Data
@SuppressWarnings("serial")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PermissionQO implements Serializable {

    @Schema(description = "关键词")
    String keyword;

    @Schema(description = "上级ID")
    String parentId;
}
