package com.itheima.controller;

import com.itheima.service.UserService;
import org.apache.dubbo.config.annotation.Reference;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    //注入Service
//    @Autowired
    @Reference
    private UserService userService;

    @RequestMapping("/sayHello")
    public String sayHello(){
        return "GGG";
//        return userService.sayHello();
    }

}

