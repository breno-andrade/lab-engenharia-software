package br.com.fatecmogi.lab_engenharia_software.model.seeder;

import br.com.fatecmogi.lab_engenharia_software.model.entity.PhoneType;
import br.com.fatecmogi.lab_engenharia_software.model.repository.PhoneTypeRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Component
public class PhoneTypeSeeder implements ApplicationRunner {

  private final PhoneTypeRepository phoneTypeRepository;

  public PhoneTypeSeeder(PhoneTypeRepository phoneTypeRepository) {
    this.phoneTypeRepository = phoneTypeRepository;
  }

  @Override
  @Transactional
  public void run(ApplicationArguments args) throws Exception {
    if (phoneTypeRepository.count() == 0) {
      List<String> phoneTypes = Arrays.asList("Pessoal", "Residencial", "Comercial", "Outro");

      for (String typeName : phoneTypes) {
        PhoneType phoneType = new PhoneType();
        phoneType.setTypeName(typeName);
        phoneTypeRepository.save(phoneType);
      }

      System.out.println("Phone types seeded successfully!");
    }
  }
}
