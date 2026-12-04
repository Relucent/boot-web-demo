package yyl.demo.component;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

/**
 * Spring Bean 列表打印器（调试用） <br>
 * 容器刷新完成后打印所有 Bean 名称与类型，便于排查装配问题。
 */
@Slf4j
@Component
public class SpringBeanPrinter implements ApplicationListener<ContextRefreshedEvent> {

    /**
     * 容器刷新完成后打印 Bean 列表 <br>
     * 输出所有 Bean 名称与类型，便于排查装配问题。
     * @param event 容器刷新事件
     */
    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        ApplicationContext context = event.getApplicationContext();
        String[] names = context.getBeanDefinitionNames();

        List<String> prints = new ArrayList<>();
        for (String name : names) {
            Object bean = context.getBean(name);
            prints.add(name + " -> " + bean.getClass().getName());
        }
        log.info("========== Spring Bean Start ==========");
        for (String print : prints) {
            log.info(print);
        }
        log.info("========== Spring Bean End ==========");
    }
}