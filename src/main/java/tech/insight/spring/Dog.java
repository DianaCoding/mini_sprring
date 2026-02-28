package tech.insight.spring;

/**
 * @BelongsProject: mini_spring
 * @BelongsPackage: tech.insight.spring
 * @Author: pengminwan
 * @CreateTime: 2026-02-27  13:01
 * @Description: TODO
 * @Version: 1.0
 */
@Component
public class Dog {
    @Autowired
    Cat cat;

    @PostConstruct
    public void init() {
        System.out.println("init dog" + cat);
    }
}