package br.com.fatecmogi.lab_engenharia_software.model.seeder;

import br.com.fatecmogi.lab_engenharia_software.model.entity.Country;
import br.com.fatecmogi.lab_engenharia_software.model.entity.State;
import br.com.fatecmogi.lab_engenharia_software.model.repository.CountryRepository;
import br.com.fatecmogi.lab_engenharia_software.model.repository.StateRepository;
import jakarta.transaction.Transactional;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class StateSeeder implements ApplicationRunner {
  private final StateRepository stateRepository;
  private final CountryRepository countryRepository;

  public StateSeeder(StateRepository stateRepository, CountryRepository countryRepository) {
    this.stateRepository = stateRepository;
    this.countryRepository = countryRepository;
  }

  @Override
  @DependsOn("countrySeeder")
  @Transactional
  public void run(ApplicationArguments args) throws Exception {
    if (stateRepository.count() == 0) {
      Optional<Country> brazil = countryRepository.findById(24L);
      if (brazil.isPresent()) {
        List<String> brazilStates = Arrays.asList(
            "Acre", "Alagoas", "Amapá", "Amazonas", "Bahia", "Ceará",
            "Distrito Federal", "Espírito Santo", "Goiás", "Maranhão",
            "Mato Grosso", "Mato Grosso do Sul", "Minas Gerais", "Pará",
            "Paraíba", "Paraná", "Pernambuco", "Piauí", "Rio de Janeiro",
            "Rio Grande do Norte", "Rio Grande do Sul", "Rondônia",
            "Roraima", "Santa Catarina", "São Paulo", "Sergipe", "Tocantins"
        );

        for (String stateName : brazilStates) {
          State state = new State();
          state.setName(stateName);
          state.setCountry(brazil.get());
          stateRepository.save(state);
        }
      }

      // Exemplo para Estados Unidos (ID 186)
      Optional<Country> usa = countryRepository.findById(186L);
      if (usa.isPresent()) {
        List<String> usaStates = Arrays.asList(
            "Alabama", "Alaska", "Arizona", "Arkansas", "California",
            "Colorado", "Connecticut", "Delaware", "Florida", "Georgia",
            "Hawaii", "Idaho", "Illinois", "Indiana", "Iowa", "Kansas",
            "Kentucky", "Louisiana", "Maine", "Maryland", "Massachusetts",
            "Michigan", "Minnesota", "Mississippi", "Missouri", "Montana",
            "Nebraska", "Nevada", "New Hampshire", "New Jersey", "New Mexico",
            "New York", "North Carolina", "North Dakota", "Ohio", "Oklahoma",
            "Oregon", "Pennsylvania", "Rhode Island", "South Carolina",
            "South Dakota", "Tennessee", "Texas", "Utah", "Vermont", "Virginia",
            "Washington", "West Virginia", "Wisconsin", "Wyoming"
        );

        for (String stateName : usaStates) {
          State state = new State();
          state.setName(stateName);
          state.setCountry(usa.get());
          stateRepository.save(state);
        }
      }

      // Exemplo para outro país, siga a mesma lógica para cada país.
      System.out.println("States seeder executed successfully!");
    }
  }
}
