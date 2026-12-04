package yyl.demo.common.env;

import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;

import com.github.relucent.base.common.lang.StringUtil;
import com.github.relucent.base.common.net.NetworkUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class BannerUtil {

    public static void printEnvironment(ApplicationContext application) {

        Environment environment = application.getEnvironment();

        String applicationName = environment.getProperty("spring.application.name");
        String hostAddress = NetworkUtil.getHostAddress();
        String serverPort = environment.getProperty("server.port");
        String servletContextPath = StringUtil.removeSuffix(//
                environment.getProperty("server.servlet.context-path"), "/"//
        );
        log.info("\n"//
                + "----------------------------------------------------------\n" //
                + "\t[Startup Success]\n" //
                + "\tApplication: {} [Startup Success]\n" //
                + "\tSwagger: http://localhost:{}{}/swagger-ui/index.html\n" //
                + "\t         http://{}:{}{}/swagger-ui/index.html\n" //
                + "----------------------------------------------------------", //
                applicationName, //
                serverPort, //
                servletContextPath, //
                hostAddress, //
                serverPort, //
                servletContextPath);
    }
}
