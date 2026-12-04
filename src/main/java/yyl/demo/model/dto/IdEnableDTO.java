package yyl.demo.model.dto;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "启用禁用_IdEnableDTO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class IdEnableDTO implements Serializable {

    @Schema(description = "ID主键")
    @NotNull(message = "ID不能为空")
    String id;

    @Schema(description = "是否可用(0禁用,1启用)")
    @NotNull(message = "是否可用标志不能为空")
    Integer enabled;
}
