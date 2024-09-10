package br.com.fatecmogi.lab_engenharia_software.controller;

import br.com.fatecmogi.lab_engenharia_software.model.entity.Address;
import br.com.fatecmogi.lab_engenharia_software.model.entity.City;
import br.com.fatecmogi.lab_engenharia_software.model.entity.Country;
import br.com.fatecmogi.lab_engenharia_software.model.entity.State;
import br.com.fatecmogi.lab_engenharia_software.model.repository.CityRepository;
import br.com.fatecmogi.lab_engenharia_software.model.repository.CountryRepository;
import br.com.fatecmogi.lab_engenharia_software.model.repository.StateRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/enderecos")
public class AddressController {

  private final CountryRepository countryRepository;
  private final StateRepository stateRepository;
  private final CityRepository cityRepository;

  public AddressController(CountryRepository countryRepository, StateRepository stateRepository, CityRepository cityRepository) {
    this.countryRepository = countryRepository;
    this.stateRepository = stateRepository;
    this.cityRepository = cityRepository;
  }

  @GetMapping("/cadastrar")
  public ModelAndView loadNewAddressPage(Address address) {
    ModelAndView modelAndView = new ModelAndView("/address/address-add");

    modelAndView.addObject("address", address);
    modelAndView.addObject("countries", countryRepository.findAll());

    return modelAndView;
  }

  @GetMapping("/estados/{countryId}")
  @ResponseBody
  public List<State> getStatesByCountry(@PathVariable Long countryId) {
    return stateRepository.findByCountryId(countryId);
  }

  @GetMapping("/cidades/{stateId}")
  @ResponseBody
  public List<City> getCitiesByState(@PathVariable Long stateId) {
    return cityRepository.findByStateId(stateId);
  }
}

