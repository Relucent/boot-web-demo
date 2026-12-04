package yyl.demo.model.vo;

import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Schema(name = "文件信息_FileVO")
@SuppressWarnings("serial")
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class FileVO implements Serializable {

    @Schema(description = "文件ID")
    String id;

    @Schema(description = "文件名称")
    String name;

    @Schema(description = "文件扩展名")
    String extension;

    @Schema(description = "文件尺寸")
    Long length;

    @Schema(description = "内容类型")
    String contentType;

    @Schema(description = "存储路径")
    private String path;
}
