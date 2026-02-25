package com.itheima.service.impl;

import com.itheima.service.UserService;
import org.apache.dubbo.config.annotation.Service;

/**
 * @Author huajieyu
 * @Date 2026/2/25 17:06
 * @Version 1.0
 * @Description TODO
 */
@Service
public class UserServiceImpl implements UserService {

    @Override
    public String sayHello() {
        return "Hello world";
    }
}
