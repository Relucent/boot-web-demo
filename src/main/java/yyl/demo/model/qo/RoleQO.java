package yyl.demo.model.qo;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Schema(name = "角色的查询条件_RoleQO")
@Accessors(chain = true)
@Data
@SuppressWarnings("serial")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleQO implements Serializable {

    @Schema(description = "关键词")
    String keyword;
}
