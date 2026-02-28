package tech.insight.spring;

/**
 * @BelongsProject: mini_spring
 * @BelongsPackage: tech.insight.spring
 * @Author: pengminwan
 * @CreateTime: 2026-02-27  11:56
 * @Description: TODO
 * @Version: 1.0
 */
@Component
public class Cat {
    @Autowired
    private Dog dog;

    @PostConstruct
    public void init() {
        System.out.println("init cat" + dog);
    }
}