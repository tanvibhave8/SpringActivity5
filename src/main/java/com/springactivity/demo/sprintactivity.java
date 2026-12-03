package com.springactivity.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class sprintactivity {

@GetMapping("/demo")
public String sprintcontrol(){
    return "Hello! this is Tanvi";
}
}
