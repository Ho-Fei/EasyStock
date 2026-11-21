
package com.easystock.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/warehouses")
    public String warehouses() {
        return "warehouse";
    }

    @GetMapping("/stock-history")
    public String stockHistory() {
        return "stock-history";
    }
}
