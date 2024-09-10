package br.com.fatecmogi.lab_engenharia_software.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "states")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "state_id"))
@SequenceGenerator(name = "state_seq", sequenceName = "states_state_id_seq", allocationSize = 1)
public class State extends BaseEntity {

  @Column(name = "state_name", nullable = false, length = 255)
  private String name;

  @ManyToOne
  @JoinColumn(name = "country_id", nullable = false)
  private Country country;

  @OneToMany(mappedBy = "state", cascade = CascadeType.ALL)
  @JsonIgnore
  private List<City> cities;
}
