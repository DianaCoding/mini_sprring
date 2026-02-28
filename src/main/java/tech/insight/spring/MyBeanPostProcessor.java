package tech.insight.spring;

/**
 * @BelongsProject: mini_spring
 * @BelongsPackage: tech.insight.spring
 * @Author: pengminwan
 * @CreateTime: 2026-02-27  14:53
 * @Description: TODO
 * @Version: 1.0
 */
@Component
public class MyBeanPostProcessor implements BeanPostProcessor{

    @Override
    public Object afterInitializeBean(Object bean, String beanName) {
        System.out.println(beanName + " initialize completed");
        return bean;
    }
}