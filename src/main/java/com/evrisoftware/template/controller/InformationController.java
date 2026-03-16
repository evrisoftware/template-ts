package com.evrisoftware.template.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/information")
public class InformationController {

    @GetMapping
    public String information(Model model) {
        model.addAttribute("title", "Information");
        return "views/information";
    }
}
