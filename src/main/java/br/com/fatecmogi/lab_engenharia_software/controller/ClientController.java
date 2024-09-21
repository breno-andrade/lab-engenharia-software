package br.com.fatecmogi.lab_engenharia_software.controller;

import br.com.fatecmogi.lab_engenharia_software.model.entity.*;
import br.com.fatecmogi.lab_engenharia_software.model.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import jakarta.persistence.EntityNotFoundException;

// TODO: Adicionar identificação de cartão principal.
// TODO: Adicionar data de expiração do cartão.
// TODO: Adicionar exibição de erros ao inserir novo cartão.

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

  @GetMapping("/{clientId}/cartoes")
  public ModelAndView loadCardListPage(@PathVariable Long clientId, CreditCard creditCard) {
    Client client = clientRepository.findById(clientId)
        .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado com id: " + clientId));

    ModelAndView modelAndView = new ModelAndView("/client/credit-card/credit-card-add");
    modelAndView.addObject("client", client);
    modelAndView.addObject("cardBrands", cardBrandRepository.findAll());
    modelAndView.addObject("creditCard", creditCard);
    return modelAndView;
  }

  @PostMapping("/{clientId}/cartoes")
  public String addNewCard(@PathVariable Long clientId, @ModelAttribute("creditCard") CreditCard novoCartao) {
    Client client = clientRepository.findById(clientId)
        .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado com id: " + clientId));

    client.getCreditCards().add(novoCartao);

    clientRepository.save(client);

    return "redirect:/clientes/" + clientId + "/cartoes";
  }

  @GetMapping("/{clientId}/cartoes/{cardId}")
  public ModelAndView loadCardEditPage(@PathVariable Long clientId, @PathVariable Long cardId) {
    Client client = clientRepository.findById(clientId)
        .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado com id: " + clientId));

    CreditCard creditCard = client.getCreditCards().stream()
        .filter(card -> card.getId().equals(cardId))
        .findFirst()
        .orElseThrow(() -> new EntityNotFoundException("Cartão não encontrado com id: " + cardId));

    ModelAndView modelAndView = new ModelAndView("/client/credit-card/credit-card-edit");
    modelAndView.addObject("creditCard", creditCard);
    modelAndView.addObject("cardBrands", cardBrandRepository.findAll());
    modelAndView.addObject("clientId", clientId); // Passa o clientId para a view

    return modelAndView;
  }

  @PutMapping("/{clientId}/cartoes/{cardId}")
  public String updateCard(@PathVariable Long clientId, @PathVariable Long cardId, @ModelAttribute("creditCard") CreditCard creditCardAtualizado) {
    Client client = clientRepository.findById(clientId)
        .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado com id: " + clientId));

    CreditCard creditCardExistente = client.getCreditCards().stream()
        .filter(card -> card.getId().equals(cardId))
        .findFirst()
        .orElseThrow(() -> new EntityNotFoundException("Cartão não encontrado com id: " + cardId));

    creditCardExistente.setNumber(creditCardAtualizado.getNumber());
    creditCardExistente.setCardholderName(creditCardAtualizado.getCardholderName());
    creditCardExistente.setBrand(creditCardAtualizado.getBrand());
    creditCardExistente.setSecurityCode(creditCardAtualizado.getSecurityCode());

    clientRepository.save(client);

    return "redirect:/clientes/" + clientId + "/cartoes";
  }

  @DeleteMapping("/{clientId}/cartoes/{cardId}")
  public String deleteCard(@PathVariable Long clientId, @PathVariable Long cardId) {
    CreditCard creditCard = creditCardRepository.findById(cardId)
        .orElseThrow(() -> new EntityNotFoundException("Cartão não encontrado com id: " + cardId));

    creditCardRepository.delete(creditCard);

    return "redirect:/clientes/" + clientId + "/cartoes";
  }
}
