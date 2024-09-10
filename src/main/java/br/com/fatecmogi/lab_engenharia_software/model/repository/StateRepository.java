package br.com.fatecmogi.lab_engenharia_software.model.repository;

import br.com.fatecmogi.lab_engenharia_software.model.entity.State;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StateRepository extends JpaRepository<State, Long> {
  List<State> findByCountryId(Long countryId);
}
