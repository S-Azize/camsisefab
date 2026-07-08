package com.fabrika.camsisefab.controller;

import com.fabrika.camsisefab.entity.Urun;
import com.fabrika.camsisefab.service.UrunService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/urun")
public class UrunController {
    @Autowired
    private UrunService urunService;

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("urunler", urunService.tumUrunler());
        return "urun/liste";
    }

    @GetMapping("/yeni")
    public String yeniForm(Model model) {
        model.addAttribute("urun", new Urun());
        return "urun/form";
    }

    @PostMapping("/kaydet")
    public String kaydet(@ModelAttribute Urun urun) {
        urunService.kaydet(urun);
        return "redirect:/urun";
    }
    @GetMapping("/guncelle/{id}")
    public String guncelleForm(@PathVariable Long id, Model model) {
        model.addAttribute("urun", urunService.idIleBul(id));
        return "urun/form";
    }

    @GetMapping("/sil/{id}")
    public String sil(@PathVariable Long id) {
        urunService.sil(id);
        return "redirect:/urun";
    }
}
