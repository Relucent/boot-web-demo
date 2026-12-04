package yyl.demo.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.github.relucent.base.common.json.JsonUtil;

import tools.jackson.databind.json.JsonMapper;
import yyl.demo.common.jackson.handler.Jackson3Handler;

/**
 * Jackson（tools.jackson）全局配置 <br>
 * 提供主 JsonMapper Bean，注册大数转字符串及扩展集合反序列化，统一日期时区。
 */
@Configuration
public class Jackson3Configuration {

    /**
     * 构建主 JsonMapper Bean <br>
     * 注册大数转字符串与扩展集合反序列化，统一日期格式与时区（tools.jackson）。
     * @return 主 JsonMapper Bean
     */
    @Bean
    @Primary
    public JsonMapper jsonMapper() {
        return jacksonHandler().getJsonMapper();
    }

    @Bean
    @Primary
    public Jackson3Handler jacksonHandler() {
        Jackson3Handler handler = Jackson3Handler.DEFAULT;
        JsonUtil.setHandler(handler);
        return handler;
    }

}
