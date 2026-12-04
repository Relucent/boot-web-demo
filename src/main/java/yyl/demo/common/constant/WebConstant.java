package yyl.demo.common.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * MVC常量
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class WebConstant {

    /** API前缀 */
    public static final String API_BASE = "/rest";

    /** 全部路径的匹配表达式 */
    public static final String ALL_PATH_PATTERN = "/**";
}
