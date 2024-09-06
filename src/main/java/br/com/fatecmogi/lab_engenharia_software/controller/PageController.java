package br.com.fatecmogi.lab_engenharia_software.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class PageController {
    @RequestMapping("/clientes")
    public ModelAndView index() {
        return new ModelAndView("index.html");
    }
}
