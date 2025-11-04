package com.example.springdi.config;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan(basePackages = "com.example.springdi")
public class AppConfig {
    @Bean
    public MessageService messageService() {
        return new EmailService();
    }
}
