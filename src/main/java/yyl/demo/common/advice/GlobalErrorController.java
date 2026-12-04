package yyl.demo.common.advice;

import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.github.relucent.base.plugin.model.Result;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class GlobalErrorController implements ErrorController {

    private static final String ERROR_PATH = "/error";
    private static final String ERROR_ATTRIBUTE_NAME = "jakarta.servlet.error.status_code";

    @RequestMapping(value = ERROR_PATH, method = { RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
            RequestMethod.DELETE })
    public Result<Object> handleError(HttpServletRequest request) {
        Object attribute = request.getAttribute(ERROR_ATTRIBUTE_NAME);
        if (attribute instanceof Integer status && status == 404) {
            return Result.of(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase(), null);
        }
        return Result.error();
    }
}