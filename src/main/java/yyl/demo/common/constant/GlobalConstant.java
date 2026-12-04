package yyl.demo.common.constant;

import java.time.ZoneId;

import com.github.relucent.base.common.constant.ZoneIdConstant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * 项目全局常量
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class GlobalConstant {
	/** 时区（使用北京时区） */
	public static final ZoneId GLOBAL_ZONE_ID = ZoneIdConstant.UTC_PLUS_8;
}
