package br.com.fatecmogi.lab_engenharia_software.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "clients")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "client_id"))
@SequenceGenerator(name = "client_seq", sequenceName = "clients_client_id_seq", allocationSize = 1)
public class Client extends BaseEntity {

  @Column(name = "full_name", nullable = false, length = 100)
  private String fullName;

  @ManyToOne
  @JoinColumn(name = "gender_id", nullable = false)
  private Gender gender;

  @Column(name = "birth_date", nullable = false)
  @Temporal(TemporalType.DATE)
  private Date birthDate;

  @Column(name = "cpf", nullable = false, length = 14)
  private String cpf;

  @Column(name = "email", nullable = false, length = 255)
  private String email;

  @Column(name = "password_hash", nullable = false, length = 255)
  private String passwordHash;
}
