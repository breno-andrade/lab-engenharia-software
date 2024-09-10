package br.com.fatecmogi.lab_engenharia_software.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "phone_types")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "type_id"))
@SequenceGenerator(name = "type_seq", sequenceName = "phone_types_type_id_seq", allocationSize = 1)
public class PhoneType extends BaseEntity {

  @NotBlank(message = "O nome do tipo de telefone é obrigatório")
  @Column(name = "type_name", nullable = false, length = 50)
  private String name;
}
