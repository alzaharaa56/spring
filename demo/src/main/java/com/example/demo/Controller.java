package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class Controller {


    @GetMapping("greet")
    public String  greeting(@RequestParam String input){
        return "Hi" + input;
    }

    @GetMapping("/hi")
    public String  p1(){
        return "Hi AL-zaharaa ";
    }



    @GetMapping("book/names")
    public List<String> books(){
        return Arrays.asList(
                "Atomic Habits",
                "Steve Jobs",
                "Becoming"
        );


    }

    @GetMapping("book/data")
    public List<Book> BookData(){
        return Arrays.asList(

                new Book("Atomic Habits" , "1"),
                new Book("Steve Jobs" , "2"),
                new Book("Becoming" , "3")
        ) ;

    }



}
