package br.com.fatecmogi.lab_engenharia_software.controller;

import br.com.fatecmogi.lab_engenharia_software.model.entity.*;
import br.com.fatecmogi.lab_engenharia_software.model.repository.GenderRepository;
import br.com.fatecmogi.lab_engenharia_software.model.repository.PhoneTypeRepository;
import br.com.fatecmogi.lab_engenharia_software.model.repository.ResidenceTypeRepository;
import br.com.fatecmogi.lab_engenharia_software.model.repository.CountryRepository;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;


@Controller
@RequestMapping("/clientes")
public class ClientController {

  private final PhoneTypeRepository phoneTypeRepository;
  private final GenderRepository genderRepository;
  private final ResidenceTypeRepository residenceTypeRepository;
  private final CountryRepository countryRepository;

  public ClientController(
      PhoneTypeRepository phoneTypeRepository,
      GenderRepository genderRepository,
      ResidenceTypeRepository residenceTypeRepository,
      CountryRepository countryRepository
  ) {
    this.phoneTypeRepository = phoneTypeRepository;
    this.genderRepository = genderRepository;
    this.residenceTypeRepository = residenceTypeRepository;
    this.countryRepository = countryRepository;
  }

  @GetMapping("")
  public ModelAndView loadClientListPage() {
    return new ModelAndView("/client/client-list");
  }


  @GetMapping("/cadastrar")
  public ModelAndView loadNewClientPage(Client client) {
    ModelAndView modelAndView = new ModelAndView("/client/client-add");

    modelAndView.addObject("client", client);
    modelAndView.addObject("phoneTypes", phoneTypeRepository.findAll());
    modelAndView.addObject("genders", genderRepository.findAll());
    modelAndView.addObject("residenceTypes", residenceTypeRepository.findAll());
    modelAndView.addObject("countries", countryRepository.findAll());

    return modelAndView;
  }


  @PostMapping("/cadastrar")
  public ModelAndView addNewClient(@Validated Client client, BindingResult bindingResult) {
    if (bindingResult.hasErrors()) {
      return loadNewClientPage(client);
    }
    // TODO: Lógica para salvar o cliente e telefone no banco de dados
    System.out.println("Cliente cadastrado");

    return new ModelAndView("redirect:/clientes");
  }
}
