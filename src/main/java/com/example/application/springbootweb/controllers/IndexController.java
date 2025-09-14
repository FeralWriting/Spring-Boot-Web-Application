package com.example.application.springbootweb.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

//Allow html to be accessed
@Controller
public class IndexController {
    @RequestMapping("/")
    String index() {
        return "index";
    }
}
