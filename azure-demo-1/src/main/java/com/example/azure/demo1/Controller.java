package com.example.azure.demo1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("/azure")
    public String show(){
        return "hi from azure";
    }

}
