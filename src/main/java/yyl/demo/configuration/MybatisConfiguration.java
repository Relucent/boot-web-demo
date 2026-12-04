package yyl.demo.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;

/**
 * _Mybatis 配置
 */
@Configuration
public class MybatisConfiguration {

    /**
     * 添加分页插件
     * @return MybatisPlus 拦截器
     */
    @Bean
    MybatisPlusInterceptor mybatisPlusInterceptor() {
        // 多数据源场景下不指定 DbType，由拦截器根据当前连接的 JDBC URL 自动识别方言
        PaginationInnerInterceptor paginationInterceptor = new PaginationInnerInterceptor();
        paginationInterceptor.setMaxLimit(5000L);
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(paginationInterceptor);
        return interceptor;
    }
}
