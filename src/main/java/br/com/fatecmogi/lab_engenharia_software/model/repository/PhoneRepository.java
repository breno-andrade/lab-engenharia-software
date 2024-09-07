package br.com.fatecmogi.lab_engenharia_software.model.repository;

import br.com.fatecmogi.lab_engenharia_software.model.entity.Phone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhoneRepository extends JpaRepository<Phone, Long> {
}
