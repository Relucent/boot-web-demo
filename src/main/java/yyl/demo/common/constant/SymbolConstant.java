package yyl.demo.common.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/** 符号常量 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SymbolConstant {
    /** 空字符串 */
    public static final String EMPTY = "";

    /** 非标记 */
    public static final String NON = "!";

    /** 默认的路径分隔符 */
    public static final String SEPARATOR = "/";

    /** 逗号 */
    public static final String COMMA = ",";

    /** 点 */
    public static final String DOT = ".";

    /** 哈希符号 */
    public static final String HASH = "#";

    /** 密码占位符 */
    public static final String PASSWORD_PLACEHOLDER = "●●●●●●";

    /** 重定向前缀 */
    public static final String REDIRECT_PREFIX = "redirect:";
}
