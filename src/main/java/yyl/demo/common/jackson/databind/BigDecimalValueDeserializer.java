package yyl.demo.common.jackson.databind;

import java.math.BigDecimal;
import java.util.Objects;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;

/**
 * BigDecimal 反序列化器 <br>
 * 将 JSON 文本安全解析为 BigDecimal，空或格式错误返回 null。
 */
public class BigDecimalValueDeserializer extends ValueDeserializer<BigDecimal> {

	public static final BigDecimalValueDeserializer INSTANCE = new BigDecimalValueDeserializer();

	/**
	 * 反序列化 BigDecimal <br>
	 * 将 JSON 文本安全解析为 BigDecimal，空或格式错误返回 null。
	 * @param parser   JSON 解析器
	 * @param context  反序列化上下文
	 * @return BigDecimal 值；解析失败返回 null
	 * @throws JacksonException 解析失败
	 */
	@Override
	public BigDecimal deserialize(JsonParser parser, DeserializationContext context) throws JacksonException {
		Objects.requireNonNull(parser, "JsonParser cannot be null");
		String rawText = parser.getString();
		if (rawText == null) {
			return null;
		}
		String content = rawText.trim();
		if (content.isBlank()) {
			return null;
		}
		try {
			return new BigDecimal(content);
		} catch (NumberFormatException e) {
			// 格式解析失败返回null
			return null;
		}
	}
}
