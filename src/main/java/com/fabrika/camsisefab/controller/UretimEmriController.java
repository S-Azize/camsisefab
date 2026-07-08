package com.fabrika.camsisefab.controller;

import com.fabrika.camsisefab.entity.UretimEmri;
import com.fabrika.camsisefab.service.UretimEmriService;
import com.fabrika.camsisefab.service.UrunService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/uretimemri")
public class UretimEmriController {
    @Autowired
    private UretimEmriService uretimEmriService;

    @Autowired
    private UrunService urunService;

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("emirler", uretimEmriService.tumEmirleri());
        return "uretimemri/liste";
    }

    @GetMapping("/yeni")
    public String yeniForm(Model model) {
        model.addAttribute("uretimEmri", new UretimEmri());
        model.addAttribute("urunler", urunService.tumUrunler());
        return "uretimemri/form";
    }

    @PostMapping("/kaydet")
    public String kaydet(@ModelAttribute UretimEmri uretimEmri) {
        uretimEmriService.kaydet(uretimEmri);
        return "redirect:/uretimemri";
    }
    @GetMapping("/guncelle/{id}")
    public String guncelleForm(@PathVariable Long id, Model model) {
        model.addAttribute("uretimEmri", uretimEmriService.idIleBul(id));
        model.addAttribute("urunler", urunService.tumUrunler());
        return "uretimemri/form";
    }

    @GetMapping("/sil/{id}")
    public String sil(@PathVariable Long id) {
        uretimEmriService.sil(id);
        return "redirect:/uretimemri";
    }
}
