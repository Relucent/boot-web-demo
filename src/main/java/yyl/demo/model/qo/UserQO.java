package yyl.demo.model.qo;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Schema(name = "用户的查询条件(UserQO)")
@Accessors(chain = true)
@Data
@SuppressWarnings("serial")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserQO implements Serializable {

    @Schema(description = "姓名")
    String keyword;

    @Schema(description = "机构ID")
    String organizationId;
}
