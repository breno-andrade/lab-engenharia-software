package br.com.fatecmogi.lab_engenharia_software.model.seeder;

import br.com.fatecmogi.lab_engenharia_software.model.entity.ResidenceType;
import br.com.fatecmogi.lab_engenharia_software.model.repository.ResidenceTypeRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class ResidenceTypeSeeder implements ApplicationRunner {

  private final ResidenceTypeRepository residenceTypeRepository;

  public ResidenceTypeSeeder(ResidenceTypeRepository residenceTypeRepository) {
    this.residenceTypeRepository = residenceTypeRepository;
  }

  @Override
  public void run(ApplicationArguments args) throws Exception {
    if (residenceTypeRepository.count() == 0) {
      List<String> residenceTypes = Arrays.asList("Casa", "Apartamento", "Outros");

      for (String typeName : residenceTypes) {
        ResidenceType residenceType = new ResidenceType();
        residenceType.setName(typeName);
        residenceTypeRepository.save(residenceType);
      }

      System.out.println("Residence types seeded successfully!");
    }
  }
}
