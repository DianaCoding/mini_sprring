package tech.insight.spring.web;

/**
 * @BelongsProject: mini_spring
 * @BelongsPackage: tech.insight.spring.web
 * @Author: pengminwan
 * @CreateTime: 2026-02-28  10:52
 * @Description: TODO
 * @Version: 1.0
 */
public class User {
    private String name;
    private Integer age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}