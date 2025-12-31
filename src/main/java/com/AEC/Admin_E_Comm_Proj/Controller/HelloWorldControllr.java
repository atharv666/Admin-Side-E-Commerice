package com.AEC.Admin_E_Comm_Proj.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldControllr {
    
    @GetMapping("/hello-world")
    public String sayHello(){
        return "Hello World. I am a Server run by Atharv Rao";
    }
}
