package com.reshu.urlshortener;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class DashboardController {

    @PostMapping("/dashboard")
    public String dashboard() {

        return "redirect:/stats";
    }
}