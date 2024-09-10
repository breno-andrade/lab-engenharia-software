package br.com.fatecmogi.lab_engenharia_software.controller;

import br.com.fatecmogi.lab_engenharia_software.model.entity.Client;
import br.com.fatecmogi.lab_engenharia_software.model.entity.Gender;
import br.com.fatecmogi.lab_engenharia_software.model.entity.PhoneType;
import br.com.fatecmogi.lab_engenharia_software.model.entity.ResidenceType;
import br.com.fatecmogi.lab_engenharia_software.model.repository.GenderRepository;
import br.com.fatecmogi.lab_engenharia_software.model.repository.PhoneTypeRepository;
import br.com.fatecmogi.lab_engenharia_software.model.repository.ResidenceTypeRepository;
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

  public ClientController(
      PhoneTypeRepository phoneTypeRepository,
      GenderRepository genderRepository,
      ResidenceTypeRepository residenceTypeRepository
  ) {
    this.phoneTypeRepository = phoneTypeRepository;
    this.genderRepository = genderRepository;
    this.residenceTypeRepository = residenceTypeRepository;
  }

  @GetMapping("")
  public ModelAndView loadClientListPage() {
    return new ModelAndView("/client/client-list");
  }


  @GetMapping("/cadastrar")
  public ModelAndView loadNewClientPage(Client client) {
    ModelAndView modelAndView = new ModelAndView("/client/client-add");

    modelAndView.addObject("client", client);

    List<PhoneType> phoneTypes = phoneTypeRepository.findAll();
    modelAndView.addObject("phoneTypes", phoneTypes);

    List<Gender> genders = genderRepository.findAll();
    modelAndView.addObject("genders", genders);

    List<ResidenceType> residenceTypes = residenceTypeRepository.findAll();
    modelAndView.addObject("residenceTypes", residenceTypes);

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
