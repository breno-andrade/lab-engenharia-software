package br.com.fatecmogi.lab_engenharia_software.model.entity;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//todo: implementar validações dos campos.

@Entity
@Table(name = "clients")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "client_id"))
@SequenceGenerator(name = "client_seq", sequenceName = "clients_client_id_seq", allocationSize = 1)
public class Client extends BaseEntity {

  @NotBlank(message = "O nome completo é obrigatório")
  @Column(name = "full_name", nullable = false, length = 100)
  private String fullName;

  @Valid
  @NotNull(message = "O gênero é obrigatório")
  @ManyToOne
  @JoinColumn(name = "gender_id", nullable = false)
  private Gender gender;

  @NotNull(message = "A data de nascimento é obrigatória")
  @Column(name = "birth_date", nullable = false)
  @Temporal(TemporalType.DATE)
  @DateTimeFormat(pattern = "dd-MM-yyyy")
  private Date birthDate;

  @NotBlank(message = "O CPF é obrigatório")
  @Column(name = "cpf", nullable = false, length = 14)
  private String cpf;

  @NotBlank(message = "O e-mail é obrigatório")
  @Column(name = "email", nullable = false, length = 255)
  private String email;

  @NotBlank(message = "A senha é obrigatória")
  @Column(name = "password_hash", nullable = false, length = 255)
  private String passwordHash;

  @Valid
  @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Phone> phones = new ArrayList<>();

  @Valid
  @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Address> addresses = new ArrayList<>();
}
