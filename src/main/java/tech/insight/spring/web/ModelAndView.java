package tech.insight.spring.web;

import java.util.HashMap;
import java.util.Map;

/**
 * @BelongsProject: mini_spring
 * @BelongsPackage: tech.insight.spring.web
 * @Author: pengminwan
 * @CreateTime: 2026-02-28  10:56
 * @Description: TODO
 * @Version: 1.0
 */
public class ModelAndView {
    private String view;

    private Map<String,String> context = new HashMap<>();

    public String getView() {
        return view;
    }

    public void setView(String view) {
        this.view = view;
    }

    public Map<String, String> getContext() {
        return context;
    }
}