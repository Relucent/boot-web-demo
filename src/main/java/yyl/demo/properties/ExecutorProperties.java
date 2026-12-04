package yyl.demo.properties;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Configuration
@ConfigurationProperties(prefix = "custom.executors")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ExecutorProperties {

    Map<String, ExecutorItem> executors = new HashMap<>();

    @Data
    @FieldDefaults(level = AccessLevel.PRIVATE)
    public static class ExecutorItem {

        Integer core;
        Integer max;
        Integer queue;

        public int getOrDefaultCore() {
            return core != null ? core : Runtime.getRuntime().availableProcessors() * 2;
        }

        public int getOrDefaultMax() {
            return max != null ? max : Runtime.getRuntime().availableProcessors() * 10;
        }

        public int getOrDefaultQueue() {
            return queue != null ? queue : 1000;
        }
    }
}
