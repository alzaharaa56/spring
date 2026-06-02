package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {


    @GetMapping("/work")
    public String  greeting(){
        return "worke";
    }

    @GetMapping("/hi")
    public String  p1(){
        return "Hi AL-zaharaa ";
    }

}
