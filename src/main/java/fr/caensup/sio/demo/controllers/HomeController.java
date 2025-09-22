package fr.caensup.sio.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping({"","/","/home"})
    public String index() {
        return "home/index";
    }

    @GetMapping("/msg/{message}")
    public String displayMessage(@PathVariable String message){
        return "home/msg";
    }

    @GetMapping("/create")
    public String createForm(){
        return "home/create";
    }
}
