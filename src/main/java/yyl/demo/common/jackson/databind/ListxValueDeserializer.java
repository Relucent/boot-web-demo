package yyl.demo.common.jackson.databind;

import java.util.Objects;

import com.github.relucent.base.common.collection.Listx;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.node.ArrayNode;
import yyl.demo.common.jackson.util.JacksonDatabindConvertUtil;

/**
 * Listx 反序列化器 <br>
 * 将 JSON 数组节点转换为 relucent 通用 Listx 集合。
 */
public class ListxValueDeserializer extends ValueDeserializer<Listx> {

    /**
     * Singleton instance to use.
     */
    public static final ListxValueDeserializer INSTANCE = new ListxValueDeserializer();

    /**
     * 反序列化 Listx <br>
     * 读取 JSON 数组节点并转换为 relucent 通用 Listx 集合。
     * @param parser  JSON 解析器
     * @param context 反序列化上下文
     * @return Listx 集合；节点为空时返回 null
     * @throws JacksonException 解析失败
     */
    @Override
    public Listx deserialize(JsonParser parser, DeserializationContext context) throws JacksonException {
        Objects.requireNonNull(parser, "JsonParser cannot be null");
        JsonNode node = parser.readValueAsTree();
        if (node == null || node.isNull() || node.isMissingNode()) {
            return null;
        }
        if (node instanceof ArrayNode arrayNode) {
            return JacksonDatabindConvertUtil.convertArray(arrayNode);
        }
        throw new IllegalArgumentException("Expected ArrayNode but got: " + node.getNodeType());
    }

}
