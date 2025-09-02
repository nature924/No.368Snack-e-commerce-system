package com.wen.entity;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 超级管理员实体类
 */
@Data
@ConfigurationProperties(prefix = "admin")
@Component
public class SuperAdmin {

    private String email;

    private String userName;

    private String password;
}
