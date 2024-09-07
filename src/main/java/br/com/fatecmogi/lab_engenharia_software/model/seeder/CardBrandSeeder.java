package br.com.fatecmogi.lab_engenharia_software.model.seeder;

import br.com.fatecmogi.lab_engenharia_software.model.entity.CardBrand;
import br.com.fatecmogi.lab_engenharia_software.model.repository.CardBrandRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Component
public class CardBrandSeeder implements ApplicationRunner {

  private final CardBrandRepository cardBrandRepository;

  public CardBrandSeeder(CardBrandRepository cardBrandRepository) {
    this.cardBrandRepository = cardBrandRepository;
  }

  @Override
  @Transactional
  public void run(ApplicationArguments args) throws Exception {
    if (cardBrandRepository.count() == 0) {
      List<String> cardBrands = Arrays.asList("Visa", "Mastercard", "American Express", "Elo", "Hipercard", "Diners Club", "Discover");
      
      for (String brandName : cardBrands) {
        CardBrand cardBrand = new CardBrand();
        cardBrand.setBrandName(brandName);
        cardBrandRepository.save(cardBrand);
      }

      System.out.println("Card brands seeded successfully!");
    }
  }
}
