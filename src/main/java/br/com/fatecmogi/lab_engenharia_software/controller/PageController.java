package br.com.fatecmogi.lab_engenharia_software.controller;

import br.com.fatecmogi.lab_engenharia_software.model.entity.Country;
import br.com.fatecmogi.lab_engenharia_software.model.repository.CountryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;

@Controller
public class PageController {
    //todo: Adicionar validações com validation nas entidades.
    //todo: Usar a controller para fazer as validações que precisam de consulta no banco.
    //todo: Usar o Repository para consultas no banco.
    //todo: Para retornar os generos por exemplo, podemos settar direto na model o retorno do getAll da tabela de generos.
    //todo: Para erros especificos adicionar em um objeto erros e retornar na model com a descrição do erro.

    @RequestMapping("/clientes")
    public ModelAndView index() {
        var model = new ModelAndView("index.html");
        model.addObject("clientes", new ArrayList<>());
        return model;
    }
}
