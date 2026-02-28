package tech.insight.spring;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/**
 * @BelongsProject: mini_spring
 * @BelongsPackage: tech.insight.spring
 * @Author: pengminwan
 * @CreateTime: 2026-02-27  11:09
 * @Description: TODO
 * @Version: 1.0
 */
public class BeanDefinition {
    private final String name;
    private final Constructor<?> constructor;
    private final Method postConstructMethod;
    private final List<Field> autowiredFields;
    private final Class<?> beanType;

    public BeanDefinition(Class<?> type) {
        Component component = type.getDeclaredAnnotation(Component.class);
        this.name =  component.name().isEmpty()? type.getSimpleName() : component.name();
        this.constructor = type.getConstructors()[0];
        this.postConstructMethod = Arrays.stream(type.getDeclaredMethods()).filter(m -> m.isAnnotationPresent(PostConstruct.class)).findFirst().orElse(null);
        this.autowiredFields = Arrays.stream(type.getDeclaredFields()).filter(f -> f.isAnnotationPresent(Autowired.class)).toList();
        this.beanType = type;
    }

    public String getName(){
        return name;
    }

    public Constructor<?> getConstructor(){
        return constructor;
    }

    public Method getPostConstructMethod(){
        return postConstructMethod;
    }

    public List<Field> getAutowiredFields() {
        return autowiredFields;
    }

    public Class<?> getBeanType() {
        return beanType;
    }

}