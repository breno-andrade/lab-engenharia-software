package br.com.fatecmogi.lab_engenharia_software.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "residence_types")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "residence_type_id"))
@SequenceGenerator(name = "residence_type_seq", sequenceName = "residence_types_residence_type_id_seq", allocationSize = 1)
public class ResidenceType extends BaseEntity {

  @NotBlank(message = "O nome do tipo de residência é obrigatório")
  @Column(name = "type_name", nullable = false, length = 100)
  private String name;

}
