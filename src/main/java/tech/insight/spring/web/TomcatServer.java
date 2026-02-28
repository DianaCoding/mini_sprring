package tech.insight.spring.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.slf4j.bridge.SLF4JBridgeHandler;
import tech.insight.spring.Autowired;
import tech.insight.spring.Component;
import tech.insight.spring.PostConstruct;

import java.io.File;
import java.io.IOException;
import java.util.logging.LogManager;

/**
 * @BelongsProject: mini_spring
 * @BelongsPackage: tech.insight.spring.web
 * @Author: pengminwan
 * @CreateTime: 2026-02-27  16:56
 * @Description: TODO
 * @Version: 1.0
 */
@Component
public class TomcatServer {
    @Autowired
    private DispatcherServlet dispatcherServlet;
    @PostConstruct
    public void start() throws LifecycleException {
        LogManager.getLogManager().reset();
        SLF4JBridgeHandler.removeHandlersForRootLogger();
        SLF4JBridgeHandler.install();
        int port = 8080;
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(port);
        tomcat.getConnector();

        String contextPath = "";
        String docBase = new File(".").getAbsolutePath();
        Context context = tomcat.addContext(contextPath, docBase);

        tomcat.addServlet(contextPath, "dispatcherServlet",dispatcherServlet);
        context.addServletMappingDecoded("/*", "dispatcherServlet");
        tomcat.start();
        //最好使用 生命周期的函数进行回调，因为start并不能保证tomcat start之后服务器就正常启动了
        System.out.println("tomcat start port: "  + port);
    }
}