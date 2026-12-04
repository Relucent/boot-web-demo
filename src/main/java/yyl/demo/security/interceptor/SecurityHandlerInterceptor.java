package yyl.demo.security.interceptor;

import org.springframework.security.access.annotation.Secured;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.AsyncHandlerInterceptor;

import com.github.relucent.base.common.json.JsonUtil;
import com.github.relucent.base.plugin.model.Result;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import yyl.demo.common.constant.IdConstant;
import yyl.demo.common.util.WebUtil;
import yyl.demo.security.Securitys;
import yyl.demo.security.model.UserPrincipal;

public class SecurityHandlerInterceptor implements AsyncHandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        if (handler instanceof HandlerMethod) {
            HandlerMethod hm = (HandlerMethod) handler;
            Secured ax = hm.getMethodAnnotation(Secured.class);
            if (ax != null) {
                UserPrincipal principal = Securitys.getPrincipal();
                String userId = principal.getId();
                String[] authorities = principal.getAuthorities();
                if (!IdConstant.ADMIN_ID.equals(userId) && !intersect(ax.value(), authorities)) {
                    response.setHeader("unauthorized-signal", "403");
                    Class<?> returnType = hm.getMethod().getReturnType();
                    if (Result.class.isAssignableFrom(returnType)) {
                        Result<?> result = Result.ofMessage(403, "没有访问该资源的权限");
                        String json = JsonUtil.encode(result);
                        WebUtil.writeJson(json, request, response);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean intersect(String[] array, String[] valueToFinds) {
        for (String value : array) {
            for (String valueToFind : valueToFinds) {
                if (valueToFind.equals(value)) {
                    return true;
                }
            }
        }
        return false;
    }
}
