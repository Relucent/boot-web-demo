package yyl.demo.common.jackson.databind;

import java.math.BigDecimal;
import java.util.Objects;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

/**
 * BigDecimal 序列化器 <br>
 * 以普通字符串形式输出 BigDecimal，避免科学计数法导致的精度丢失。
 */
public class BigDecimalValueSerializer extends ValueSerializer<BigDecimal> {

	public static final BigDecimalValueSerializer INSTANCE = new BigDecimalValueSerializer();

	/**
	 * 序列化 BigDecimal <br>
	 * 以普通字符串形式写出，null 值输出 JSON null。
	 * @param decimal BigDecimal 值
	 * @param gen     JSON 生成器
	 * @param ctxt    序列化上下文
	 */
	@Override
	public void serialize(BigDecimal decimal, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
		Objects.requireNonNull(gen, "JsonGenerator must not be null");
		if (decimal == null) {
			gen.writeNull();
		} else {
			gen.writeString(decimal.toPlainString());
		}
	}
}