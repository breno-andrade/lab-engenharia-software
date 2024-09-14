package br.com.fatecmogi.lab_engenharia_software.controller;

import br.com.fatecmogi.lab_engenharia_software.model.entity.*;
import br.com.fatecmogi.lab_engenharia_software.model.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import jakarta.persistence.EntityNotFoundException;


import java.util.List;


@Controller
@RequestMapping("/clientes")
public class ClientController {

  private final PhoneTypeRepository phoneTypeRepository;
  private final GenderRepository genderRepository;
  private final ResidenceTypeRepository residenceTypeRepository;
  private final CountryRepository countryRepository;
  private final CreditCardRepository creditCardRepository;
  private final CardBrandRepository cardBrandRepository;
  private final ClientRepository clientRepository;

  public ClientController(
      PhoneTypeRepository phoneTypeRepository,
      GenderRepository genderRepository,
      ResidenceTypeRepository residenceTypeRepository,
      CountryRepository countryRepository,
      CreditCardRepository creditCardRepository,
      CardBrandRepository cardBrandRepository,
      ClientRepository clientRepository
  ) {
    this.phoneTypeRepository = phoneTypeRepository;
    this.genderRepository = genderRepository;
    this.residenceTypeRepository = residenceTypeRepository;
    this.countryRepository = countryRepository;
    this.creditCardRepository = creditCardRepository;
    this.cardBrandRepository = cardBrandRepository;
    this.clientRepository = clientRepository;
  }

  @GetMapping("")
  public ModelAndView loadClientListPage() {
    ModelAndView modelAndViel = new ModelAndView("/client/client-list");

    modelAndViel.addObject("clients", clientRepository.findAll());
    return modelAndViel;
  }

  @GetMapping("/{id}")
  public ModelAndView loadClientDetailsPage(@PathVariable Long id) {
    Client client = clientRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado com id: " + id));

    ModelAndView modelAndView = new ModelAndView("/client/client-details");
    modelAndView.addObject("client", client);
    return modelAndView;
  }


  @GetMapping("/cadastrar")
  public ModelAndView loadNewClientPage(Client client) {
    ModelAndView modelAndView = new ModelAndView("/client/client-add");

    modelAndView.addObject("client", client);
    modelAndView.addObject("phoneTypes", phoneTypeRepository.findAll());
    modelAndView.addObject("genders", genderRepository.findAll());
    modelAndView.addObject("residenceTypes", residenceTypeRepository.findAll());
    modelAndView.addObject("countries", countryRepository.findAll());
    modelAndView.addObject("creditCards", creditCardRepository.findAll());
    modelAndView.addObject("cardBrands", cardBrandRepository.findAll());

    return modelAndView;
  }


  @PostMapping("/cadastrar")
  public ModelAndView addNewClient(@Validated Client client, BindingResult bindingResult) {
    if (bindingResult.hasErrors()) {
      return loadNewClientPage(client);
    }
    // TODO: Adicionar validações para garantir regras de negócio
    System.out.println("Cliente cadastrado");

    clientRepository.save(client);
    return new ModelAndView("redirect:/clientes");
  }
}
