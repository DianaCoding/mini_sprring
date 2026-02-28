package tech.insight.spring.web;

import com.alibaba.fastjson2.JSONObject;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tech.insight.spring.BeanPostProcessor;
import tech.insight.spring.Component;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @BelongsProject: mini_spring
 * @BelongsPackage: tech.insight.spring.web
 * @Author: pengminwan
 * @CreateTime: 2026-02-27  17:16
 * @Description: TODO
 * @Version: 1.0
 */
@Component
public class DispatcherServlet  extends HttpServlet implements BeanPostProcessor {
    private Map<String,WebHandler> handlerMap = new HashMap<>();

    private static final Pattern PATTERN = Pattern.compile("shengsheng\\{(.*?)}");
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        WebHandler handler = findHandler(req);
        if(handler == null) {
            resp.setContentType("text/html");
            resp.getWriter().write("<h1>Error 你的请求没有对应的处理器 </h1> <br>" );
            return;
        }
        try {
            Object controllerBean = handler.getControllerBean();
            Object[] args = resolveArgs(req, handler.getMethod());
            Object result = handler.getMethod().invoke(controllerBean, args);
            switch (handler.getResultType()) {
                case HTML -> {
                    resp.setContentType("text/html");
                    resp.getWriter().write(result.toString() );
                }
                case JSON -> {
                    resp.setContentType("application/json;charset=UTF-8");
                    resp.getWriter().write(JSONObject.toJSONString(result));
                }
                case LOCAL -> {
                    ModelAndView mv = (ModelAndView) result;
                    String view = mv.getView();
                    InputStream resourceAsStream = this.getClass().getClassLoader().getResourceAsStream(view);
                    try(resourceAsStream) {
                        String html = new String(resourceAsStream.readAllBytes());
                        html = renderTemplate(html, mv.getContext());
                        resp.setContentType("text/html;charset=UTF-8");
                        resp.getWriter().write(html);
                    }
                }
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private String renderTemplate(String template, Map<String, String> context) {
        Matcher matcher = PATTERN.matcher(template);
        StringBuilder sb = new StringBuilder();
        while (matcher.find()) {
            String key = matcher.group(1);
            String value = context.getOrDefault(key, "");
            matcher.appendReplacement(sb, value);
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    private Object[] resolveArgs(HttpServletRequest req, Method method) {
        Parameter[] parameters = method.getParameters();
        Object[] args = new Object[parameters.length];
        for (int i = 0; i < parameters.length; i++) {
            Parameter parameter = parameters[i];
            String value = null;
            Param param = parameter.getAnnotation(Param.class);
            if(param != null) {
                value = req.getParameter(param.value());
            } else {
                value = req.getParameter(parameter.getName());
            }
            Class<?> type = parameter.getType();
            if(String.class.isAssignableFrom( type)){
                args[i] = value;
            } else if(Integer.class.isAssignableFrom( type)){
                args[i] = Integer.parseInt(value);
            } else {
                args[i] = null;
            }
        }
        return args;
    }

    private WebHandler findHandler(HttpServletRequest req) {
         return handlerMap.get(req.getRequestURI());
        //localhost:8080/a/b
    }

    @Override
    public Object afterInitializeBean(Object bean, String beanName) {
        if(!bean.getClass().isAnnotationPresent(Controller.class)){
            return bean;
        }
        RequestMapping classRequestMapping = bean.getClass().getAnnotation(RequestMapping.class);
        String classUrl = classRequestMapping != null? classRequestMapping.value() : "";
        Arrays.stream(bean.getClass().getDeclaredMethods()).filter(method -> method.isAnnotationPresent(RequestMapping.class))
                .forEach(method -> {
                    RequestMapping methodRequestMapping = method.getAnnotation(RequestMapping.class);
                    String key = classUrl.concat(methodRequestMapping.value());
                    WebHandler webHandler = new WebHandler(bean, method);
                    if(handlerMap.put(key, webHandler) != null) {
                        throw new RuntimeException("重复的url" + key);
                    }
                });
        return bean;
    }
}