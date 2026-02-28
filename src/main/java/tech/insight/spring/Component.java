package tech.insight.spring;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
*@BelongsProject: mini_spring
*@BelongsPackage: tech.insight.spring
*@Author: pengminwan
*@CreateTime: 2026-02-27  10:59
*@Description: TODO
*@Version: 1.0
*/
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Component {
    String name() default "";
}
