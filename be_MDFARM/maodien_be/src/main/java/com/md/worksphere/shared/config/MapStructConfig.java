package com.md.worksphere.shared.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {
    "com.md.worksphere.user.mapper",
    "com.md.worksphere.auth.mapper"
})
public class MapStructConfig {
}
