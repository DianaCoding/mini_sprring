package tech.insight.spring.web;

import tech.insight.spring.Component;

/**
 * @BelongsProject: mini_spring
 * @BelongsPackage: tech.insight.spring.web
 * @Author: pengminwan
 * @CreateTime: 2026-02-27  17:13
 * @Description: TODO
 * @Version: 1.0
 */
@Controller
@Component
@RequestMapping("/hello")
public class HelloController{
    //localhost:port/hello/a
    @RequestMapping("/a")
    public String hello(@Param("name") String name, @Param("age") Integer age) {
        return String.format("<h1>hello world</h1><br> name : %s age: %s",name, age);
    }

    @RequestMapping("/json")
    @ResponseBody
    public User json(@Param("name") String name, @Param("age") Integer age) {
        User user = new User();
        user.setName(name);
        user.setAge(age);
        return user;
    }

    @RequestMapping("/html")
    public ModelAndView html(@Param("name") String name, @Param("age") Integer age) {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setView("index.html");
        modelAndView.getContext().put("name", name);
        modelAndView.getContext().put("age", age.toString());
        return modelAndView;
    }
}