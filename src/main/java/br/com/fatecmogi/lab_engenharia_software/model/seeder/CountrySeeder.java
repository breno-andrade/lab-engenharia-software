package br.com.fatecmogi.lab_engenharia_software.model.seeder;

import br.com.fatecmogi.lab_engenharia_software.model.entity.Country;
import br.com.fatecmogi.lab_engenharia_software.model.repository.CountryRepository;
import jakarta.transaction.Transactional;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class CountrySeeder implements ApplicationRunner {
  private final CountryRepository countryRepository;

  public CountrySeeder(CountryRepository countryRepository) {
    this.countryRepository = countryRepository;
  }

  @Override
  @Transactional
  public void run(ApplicationArguments args) throws Exception {
    if (countryRepository.count() == 0) {
      List<String> countries = Arrays.asList(
          "Afghanistan", "Albania", "Algeria", "Andorra", "Angola",
          "Antigua and Barbuda", "Argentina", "Armenia", "Australia",
          "Austria", "Azerbaijan", "Bahamas", "Bahrain", "Bangladesh",
          "Barbados", "Belarus", "Belgium", "Belize", "Benin", "Bhutan",
          "Bolivia", "Bosnia and Herzegovina", "Botswana", "Brazil",
          "Brunei", "Bulgaria", "Burkina Faso", "Burundi", "Cabo Verde",
          "Cambodia", "Cameroon", "Canada", "Central African Republic",
          "Chad", "Chile", "China", "Colombia", "Comoros", "Congo",
          "Congo, Democratic Republic of the", "Costa Rica", "Croatia",
          "Cuba", "Cyprus", "Czech Republic", "Denmark", "Djibouti",
          "Dominica", "Dominican Republic", "Ecuador", "Egypt", "El Salvador",
          "Equatorial Guinea", "Eritrea", "Estonia", "Eswatini", "Ethiopia",
          "Fiji", "Finland", "France", "Gabon", "Gambia", "Georgia",
          "Germany", "Ghana", "Greece", "Grenada", "Guatemala", "Guinea",
          "Guinea-Bissau", "Guyana", "Haiti", "Honduras", "Hungary", "Iceland",
          "India", "Indonesia", "Iran", "Iraq", "Ireland", "Israel",
          "Italy", "Ivory Coast", "Jamaica", "Japan", "Jordan", "Kazakhstan",
          "Kenya", "Kiribati", "Kuwait", "Kyrgyzstan", "Laos", "Latvia",
          "Lebanon", "Lesotho", "Liberia", "Libya", "Liechtenstein", "Lithuania",
          "Luxembourg", "Madagascar", "Malawi", "Malaysia", "Maldives",
          "Mali", "Malta", "Marshall Islands", "Mauritania", "Mauritius",
          "Mexico", "Micronesia", "Moldova", "Monaco", "Mongolia", "Montenegro",
          "Morocco", "Mozambique", "Myanmar", "Namibia", "Nauru", "Nepal",
          "Netherlands", "New Zealand", "Nicaragua", "Niger", "Nigeria",
          "North Korea", "North Macedonia", "Norway", "Oman", "Pakistan",
          "Palau", "Panama", "Papua New Guinea", "Paraguay", "Peru",
          "Philippines", "Poland", "Portugal", "Qatar", "Romania",
          "Russia", "Rwanda", "Saint Kitts and Nevis", "Saint Lucia",
          "Saint Vincent and the Grenadines", "Samoa", "San Marino",
          "Sao Tome and Principe", "Saudi Arabia", "Senegal", "Serbia",
          "Seychelles", "Sierra Leone", "Singapore", "Slovakia", "Slovenia",
          "Solomon Islands", "Somalia", "South Africa", "South Korea",
          "South Sudan", "Spain", "Sri Lanka", "Sudan", "Suriname",
          "Sweden", "Switzerland", "Syria", "Taiwan", "Tajikistan",
          "Tanzania", "Thailand", "Timor-Leste", "Togo", "Tonga",
          "Trinidad and Tobago", "Tunisia", "Turkey", "Turkmenistan",
          "Tuvalu", "Uganda", "Ukraine", "United Arab Emirates",
          "United Kingdom", "United States", "Uruguay", "Uzbekistan",
          "Vanuatu", "Vatican City", "Venezuela", "Vietnam", "Yemen",
          "Zambia", "Zimbabwe"
      );

      for (String countryName : countries) {
        Country country = new Country();
        country.setName(countryName);
        countryRepository.save(country);
      }
      System.out.println("Countries seeder executed successfully!");
    }
  }
}
