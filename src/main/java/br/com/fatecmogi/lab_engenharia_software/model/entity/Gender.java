package br.com.fatecmogi.lab_engenharia_software.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "genders")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "gender_id"))
@SequenceGenerator(name = "gender_seq", sequenceName = "genders_gender_id_seq", allocationSize = 1)
public class Gender extends BaseEntity {

  @NotBlank(message = "O nome do gênero é obrigatório")
  @Column(name = "gender_name", nullable = false, length = 50)
  private String name;
}
