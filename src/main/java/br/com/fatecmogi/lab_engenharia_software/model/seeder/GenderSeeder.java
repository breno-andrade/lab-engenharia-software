package br.com.fatecmogi.lab_engenharia_software.model.seeder;

import br.com.fatecmogi.lab_engenharia_software.model.entity.Gender;
import br.com.fatecmogi.lab_engenharia_software.model.repository.GenderRepository;
import jakarta.transaction.Transactional;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class GenderSeeder implements ApplicationRunner {

  private final GenderRepository genderRepository;

  public GenderSeeder(GenderRepository genderRepository) {
    this.genderRepository = genderRepository;
  }

  @Override
  @Transactional
  public void run(ApplicationArguments args) throws Exception {
    if (genderRepository.count() == 0) {
      List<String> genders = Arrays.asList("Masculino", "Feminino", "Prefiro não informar");

      for (String genderName : genders) {
        Gender gender = new Gender();
        gender.setGenderName(genderName);
        genderRepository.save(gender);
      }

      System.out.println("Genders seeded successfully!");
    }
  }
}
