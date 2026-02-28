package tech.insight.spring.web;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @BelongsProject: mini_spring
 * @BelongsPackage: tech.insight.spring.web
 * @Author: pengminwan
 * @CreateTime: 2026-02-27  17:03
 * @Description: TODO
 * @Version: 1.0
 */
@Target({ElementType.TYPE,ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface RequestMapping {
    String value();
}
