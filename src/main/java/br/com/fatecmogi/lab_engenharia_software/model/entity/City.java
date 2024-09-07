package br.com.fatecmogi.lab_engenharia_software.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cities")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "city_id"))
@SequenceGenerator(name = "city_seq", sequenceName = "cities_city_id_seq", allocationSize = 1)
public class City extends BaseEntity {
  @Column(name = "city_name", nullable = false, length = 255)
  private String name;

  @ManyToOne
  @JoinColumn(name = "state_id", nullable = false)
  private State state;
}
