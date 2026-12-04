package yyl.demo.model.ro;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "许可信息_PermissionInfoRO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PermissionInfoRO implements Serializable {

    @Schema(description = "主键")
    String id;

    @Schema(description = "编码")
    String code;
}