package tech.insight.spring.web;

import java.lang.reflect.Method;

/**
 * @BelongsProject: mini_spring
 * @BelongsPackage: tech.insight.spring.web
 * @Author: pengminwan
 * @CreateTime: 2026-02-27  17:24
 * @Description: TODO
 * @Version: 1.0
 */
public class WebHandler {
    private final  Object controllerBean;

    private final Method method;

    private final ResultType resultType;

    public WebHandler(Object controllerBean, Method method) {
        this.controllerBean = controllerBean;
        this.method = method;
        this.resultType = resolveResultType(controllerBean, method);
    }

    private ResultType resolveResultType(Object controllerBean, Method method) {
        if(method.isAnnotationPresent(ResponseBody.class)){
            return ResultType.JSON;
        }
        if(method.getReturnType() ==  ModelAndView.class) {
            return ResultType.LOCAL;
        }
        return ResultType.HTML;
    }

    public Method getMethod() {
        return method;
    }

    public Object getControllerBean() {
        return controllerBean;
    }

    public ResultType getResultType() {
        return resultType;
    }

    enum ResultType{
        JSON,HTML,LOCAL
    }
}