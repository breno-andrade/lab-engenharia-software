package br.com.fatecmogi.lab_engenharia_software.model.entity;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "phones")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "phone_id"))
@SequenceGenerator(name = "phone_seq", sequenceName = "phones_phone_id_seq", allocationSize = 1)
public class Phone extends BaseEntity {

  @NotBlank(message = "O número de telefone é obrigatório")
  @Column(name = "phone_number", nullable = false, length = 20)
  private String phoneNumber;

  @Valid
  @NotNull(message = "O tipo de telefone é obrigatório")
  @ManyToOne
  @JoinColumn(name = "type_id", nullable = false)
  private PhoneType phoneType;

  @ManyToOne
  @JoinColumn(name = "client_id", nullable = false)
  private Client client;
}
