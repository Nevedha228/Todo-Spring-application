package niveproject.helloworld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloworldController {
    @GetMapping("/h")
    String sayhelloworld() {
        return "hello Nive";
    }
    @GetMapping("/sum")
    int welcome() {
        int a = 20;
        int b = 30;
        return a + b;
    }
    @GetMapping("/hello")
    String get(@RequestParam String name){
        return "how are you " + name + "?";
        }
    }

