package br.com.fatecmogi.lab_engenharia_software.model.repository;

import br.com.fatecmogi.lab_engenharia_software.model.entity.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {
}
