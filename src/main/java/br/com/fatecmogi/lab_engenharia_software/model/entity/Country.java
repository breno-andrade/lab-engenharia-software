package br.com.fatecmogi.lab_engenharia_software.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "countries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "country_id"))  // Renomeando a coluna 'id' para 'country_id'
public class Country extends BaseEntity {
  @Column(name = "country_name", nullable = false)
  private String name;
}
