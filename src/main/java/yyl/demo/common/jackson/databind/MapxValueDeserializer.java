package yyl.demo.common.jackson.databind;

import java.util.Objects;

import com.github.relucent.base.common.collection.Mapx;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.node.ObjectNode;
import yyl.demo.common.jackson.util.JacksonDatabindConvertUtil;

/**
 * Mapx 反序列化器 <br>
 * 将 JSON 对象节点转换为 relucent 通用 Mapx 集合。
 */
public class MapxValueDeserializer extends ValueDeserializer<Mapx> {

    /**
     * Singleton instance to use.
     */
    public static final MapxValueDeserializer INSTANCE = new MapxValueDeserializer();

    /**
     * 反序列化 Mapx <br>
     * 读取 JSON 对象节点并转换为 relucent 通用 Mapx 集合。
     * @param parser  JSON 解析器
     * @param context 反序列化上下文
     * @return Mapx 集合；节点为空时返回 null
     * @throws JacksonException 解析失败
     */
    @Override
    public Mapx deserialize(JsonParser parser, DeserializationContext context) throws JacksonException {
        Objects.requireNonNull(parser, "JsonParser cannot be null");
        JsonNode node = parser.readValueAsTree();
        if (node == null || node.isNull() || node.isMissingNode()) {
            return null;
        }
        if (node instanceof ObjectNode objectNode) {
            return JacksonDatabindConvertUtil.convertObject(objectNode);
        }
        throw new IllegalArgumentException("Expected ObjectNode but got: " + node.getNodeType());
    }

}
