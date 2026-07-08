package com.fabrika.camsisefab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

public class AnaSayfaController {
    @GetMapping("/")
    public String anaSayfa() {
        return "index";
    }
}
