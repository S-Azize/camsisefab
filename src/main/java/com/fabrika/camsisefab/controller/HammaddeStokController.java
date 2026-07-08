package com.fabrika.camsisefab.controller;

import com.fabrika.camsisefab.entity.HammaddeStok;
import com.fabrika.camsisefab.service.HammaddeStokService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/hammadde")
public class HammaddeStokController {
    @Autowired
    private HammaddeStokService hammaddeStokService;

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("stoklar", hammaddeStokService.tumStoklar());
        return "hammadde/liste";
    }

    @GetMapping("/yeni")
    public String yeniForm(Model model) {
        model.addAttribute("hammaddeStok", new HammaddeStok());
        return "hammadde/form";
    }

    @PostMapping("/kaydet")
    public String kaydet(@ModelAttribute HammaddeStok hammaddeStok) {
        hammaddeStokService.kaydet(hammaddeStok);
        return "redirect:/hammadde";
    }
    @GetMapping("/guncelle/{id}")
    public String guncelleForm(@PathVariable Long id, Model model) {
        model.addAttribute("hammaddeStok", hammaddeStokService.idIleBul(id));
        return "hammadde/form";
    }

    @GetMapping("/sil/{id}")
    public String sil(@PathVariable Long id) {
        hammaddeStokService.sil(id);
        return "redirect:/hammadde";
    }
}
