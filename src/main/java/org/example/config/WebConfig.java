package org.example.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 配置类，用于配置Web相关的功能
 * 实现WebMvcConfigurer接口，自定义MVC配置
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {
    /**
     * 添加资源处理器，用于处理静态资源
     * @param registry 资源处理器注册表，用于注册资源处理器
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 注册一个资源处理器，处理"/upload/**"路径的请求
        // 将这些请求映射到系统当前目录下的upload文件夹
        registry.addResourceHandler("/upload/**")
                .addResourceLocations("file:" + System.getProperty("user.dir") + "/upload/");
    }
}