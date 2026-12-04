package yyl.demo.common.jackson.handler;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.github.relucent.base.common.collection.Listx;
import com.github.relucent.base.common.collection.Mapx;
import com.github.relucent.base.common.json.JsonHandler;
import com.github.relucent.base.common.logging.Logger;
import com.github.relucent.base.common.reflect.TypeReference;

import tools.jackson.core.json.JsonReadFeature;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.MapperFeature;
import tools.jackson.databind.ObjectWriter;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.cfg.DateTimeFeature;
import tools.jackson.databind.cfg.EnumFeature;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.module.SimpleModule;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;
import tools.jackson.databind.type.TypeFactory;
import yyl.demo.common.constant.GlobalConstant;
import yyl.demo.common.jackson.databind.BigDecimalValueDeserializer;
import yyl.demo.common.jackson.databind.BigDecimalValueSerializer;
import yyl.demo.common.jackson.databind.ListxValueDeserializer;
import yyl.demo.common.jackson.databind.MapxValueDeserializer;
import yyl.demo.common.jackson.util.JacksonDatabindConvertUtil;

/**
 * JSON处理器 （基于JACKSON3实现）
 */
public class Jackson3Handler implements JsonHandler {

    // ===================================Fields==============================================
    public static final Jackson3Handler DEFAULT = new Jackson3Handler();
    private final Logger logger = Logger.getLogger(getClass());
    private final JsonMapper jsonMapper;
    private final ObjectWriter prettyWriter;
    private final ObjectWriter ignoreNullWriter;

    // ===================================Constructors========================================
    /**
     * 构造函数(使用指定 {@link JsonMapper})
     * @param jsonMapper JSON映射
     */
    public Jackson3Handler(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper.rebuild().build();
        this.prettyWriter = jsonMapper.writerWithDefaultPrettyPrinter();
        this.ignoreNullWriter = jsonMapper.rebuild()//
                .changeDefaultPropertyInclusion(incl -> incl.withValueInclusion(JsonInclude.Include.NON_NULL))//
                .build().writer();
    }

    /**
     * 构造函数(使用指定默认JSON映射)
     */
    public Jackson3Handler() {
        this(getDefaultJsonMapper());
    }

    // ===================================OverrideMethods=====================================
    /**
     * 将JAVA对象编码为JSON字符串
     * @param src JAVA对象
     * @return 对象的JSON字符串
     */
    @Override
    public String encode(Object src) {
        try {
            return jsonMapper.writeValueAsString(src);
        } catch (Throwable e) {
            logger.warn("#", e);
            return null;
        }
    }

    /**
     * 将JAVA对象编码为带缩进打印格式的JSON字符串对象
     * @param value JAVA对象
     * @return 对象的JSON字符串
     */
    public String encodePretty(Object value) {
        try {
            return prettyWriter.writeValueAsString(value);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /**
     * 将JAVA对象编码为带缩进打印格式的JSON字符串对象，忽略null字段
     * @param value JAVA对象
     * @return 对象的JSON字符串
     */
    public String encodeIgnoreNull(Object value) {
        try {
            return ignoreNullWriter.writeValueAsString(value);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /**
     * 将JSON字符串解码为JAVA对象
     * @param <T>  对象泛型
     * @param json 对象的JSON字符串
     * @param type JAVA对象类型
     * @return JSON对应的JAVA对象，如果无法解析将返回NULL
     */
    @Override
    public <T> T decode(String json, Class<T> type) {
        return decode(json, type, null);
    }

    /**
     * 将JSON字符串，解码为JAVA对象
     * @param <T>          对象泛型
     * @param json         JSON字符串
     * @param type         JAVA对象类型
     * @param defaultValue 默认值
     * @return JSON对应的JAVA对象，如果无法解析将返回默认值.
     */
    public <T> T decode(String json, Class<T> type, T defaultValue) {
        try {
            return jsonMapper.readValue(json, type);
        } catch (Throwable e) {
            logger.warn("#", e);
            return defaultValue;
        }
    }

    /**
     * 将JSON字符串，解码为JAVA对象
     * @param <T>   对象泛型
     * @param json  JSON字符串
     * @param token 类型标记
     * @return JSON对应的JAVA对象，如果无法解析将返回默认值.
     */
    @Override
    public <T> T decode(String json, TypeReference<T> token) {
        try {
            TypeFactory typeFactory = jsonMapper.getTypeFactory();
            JavaType valueType = typeFactory.constructType(token.getType());
            return jsonMapper.readValue(json, valueType);
        } catch (Throwable e) {
            logger.error("#", e);
            return null;
        }
    }

    /**
     * 将JSON字符串，解码为Map对象(该方法依赖于JACKSON类库)
     * @param json JSON字符串
     * @return JSON对应的Map对象，如果无法解析将返回NULL.
     */
    @Override
    public Mapx decodeMap(String json) {
        try {
            return JacksonDatabindConvertUtil.convertObject((ObjectNode) jsonMapper.readTree(json));
        } catch (Throwable e) {
            logger.error("#", e);
            return null;
        }
    }

    /**
     * 将JSON字符串，解码为List对象
     * @param json JSON字符串
     * @return JSON对应的List对象，如果无法解析将返回NULL.
     */
    @Override
    public Listx decodeList(String json) {
        try {
            return JacksonDatabindConvertUtil.convertArray((ArrayNode) jsonMapper.readTree(json));
        } catch (Throwable e) {
            logger.error("#", e);
            return null;
        }
    }

    // ===================================Methods=============================================
    /**
     * 将JSON对象转化为指定类型的JAVA对象
     * @param <T>  JAVA对象泛型
     * @param node JAVA对象（可序列化的）
     * @param type JAVA对象类型
     * @return 转换后的JAVA对象
     */
    public <T> T convertValue(Object node, Class<T> type) {
        if (node == null) {
            return null;
        }
        return jsonMapper.convertValue(node, type);
    }

    /**
     * 将JSON对象转化为指定类型的JAVA对象
     * @param <T>   JAVA对象泛型
     * @param node  JAVA对象（可序列化的）
     * @param token 类型标记
     * @return 转换后的JAVA对象
     */
    public <T> T convertValue(Object node, TypeReference<T> token) {
        if (node == null) {
            return null;
        }
        try {
            TypeFactory typeFactory = jsonMapper.getTypeFactory();
            JavaType valueType = typeFactory.constructType(token.getType());
            return jsonMapper.convertValue(node, valueType);
        } catch (Throwable e) {
            logger.error("#", e);
            return null;
        }
    }

    /**
     * 将JSON对象转化为指定类型的JAVA对象
     * @param <T>   JAVA对象泛型
     * @param node  JAVA对象（可序列化的）
     * @param token 类型标记
     * @return 转换后的JAVA对象
     */
    public <T> T convertValue(Object node, tools.jackson.core.type.TypeReference<T> token) {
        if (node == null) {
            return null;
        }
        try {
            TypeFactory typeFactory = jsonMapper.getTypeFactory();
            JavaType valueType = typeFactory.constructType(token.getType());
            return jsonMapper.convertValue(node, valueType);
        } catch (Throwable e) {
            logger.error("#", e);
            return null;
        }
    }

    /**
     * 将JSON字符串，解码为JAVA对象
     * @param <T>   对象泛型
     * @param json  JSON字符串
     * @param token 类型标记
     * @return JSON对应的JAVA对象，如果无法解析将返回默认值.
     */
    public <T> T decode(String json, tools.jackson.core.type.TypeReference<T> token) {
        try {
            return jsonMapper.readValue(json, token);
        } catch (Throwable e) {
            logger.error("#", e);
            return null;
        }
    }

    /**
     * 将JSON字符串解码为JSON对象
     * @param json 对象的JSON字符串
     * @return JSON对象，如果无法解析将返回NULL
     */
    public JsonNode decode(String json) {
        try {
            return jsonMapper.readValue(json, JsonNode.class);
        } catch (Exception e) {
            logger.warn("#", e);
            return null;
        }
    }

    /**
     * 将JSON对象转化为指定类型的JAVA对象
     * @param <T>   JAVA对象泛型
     * @param node  JSON对象
     * @param token 类型标记
     * @return 转换后的JAVA对象
     */
    public <T> T convertValue(JsonNode node, tools.jackson.core.type.TypeReference<T> token) {
        if (node == null) {
            return null;
        }
        try {
            return jsonMapper.convertValue(node, token);
        } catch (Throwable e) {
            logger.error("#", e);
            return null;
        }
    }

    /**
     * 创建一个 JSON对象
     * @return JSON对象
     */
    public ObjectNode createObjectNode() {
        return jsonMapper.createObjectNode();
    }

    /**
     * 创建一个 JSON数组对象
     * @return JSON数组对象
     */
    public ArrayNode createArrayNode() {
        return jsonMapper.createArrayNode();
    }

    /**
     * 获得JSON对象映射器
     * @return JSON对象映射器
     */
    public JsonMapper getJsonMapper() {
        return jsonMapper;
    }

    // ===================================StaticMethods=======================================
    /**
     * 获得默认的JSON对象映射器
     * @return 获得JSON对象映射器
     */
    public static JsonMapper getDefaultJsonMapper() {
        SimpleModule module = new SimpleModule();

        // 将大数字转换为 String 类型
        module.addSerializer(BigDecimal.class, BigDecimalValueSerializer.INSTANCE);
        module.addDeserializer(BigDecimal.class, BigDecimalValueDeserializer.INSTANCE);
        module.addDeserializer(Mapx.class, MapxValueDeserializer.INSTANCE);
        module.addDeserializer(Listx.class, ListxValueDeserializer.INSTANCE);

        return JsonMapper.builder()//
                // JSON 解析特性：支持 // 和 /* */ 注释
                .enable(JsonReadFeature.ALLOW_JAVA_COMMENTS)
                // JSON 解析特性：支持字段名不加引号
                .enable(JsonReadFeature.ALLOW_UNQUOTED_PROPERTY_NAMES)
                // JSON 解析特性：支持单引号字符串
                .enable(JsonReadFeature.ALLOW_SINGLE_QUOTES)
                // 反序列化特性：忽略未知字段
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                // 反序列化特性：单值解析为数组
                .enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
                // 反序列化特性：枚举未知值使用默认值
                .enable(EnumFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)
                // 反序列化特性：禁止时区自动调整
                .disable(DateTimeFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE)
                // 序列化特性：空 Bean 输出 {}
                .disable(SerializationFeature.FAIL_ON_EMPTY_BEANS)
                // 序列化特性：不输出时间戳
                .disable(DateTimeFeature.WRITE_DATES_AS_TIMESTAMPS)
                // 属性顺序：按 Java 类定义顺序输出
                .disable(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY)
                // 默认字段包含规则：NON_NULL
                .changeDefaultPropertyInclusion(incl -> incl.withValueInclusion(JsonInclude.Include.NON_NULL))
                // 日期格式
                .defaultDateFormat(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss"))
                // 时区
                .defaultTimeZone(TimeZone.getTimeZone(GlobalConstant.GLOBAL_ZONE_ID))
                // 注册自定义 Module
                .addModule(module)
                // 构建JsonMapper
                .build();
    }
}
