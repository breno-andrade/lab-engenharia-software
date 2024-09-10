package br.com.fatecmogi.lab_engenharia_software.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "addresses")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "address_id"))
@SequenceGenerator(name = "address_seq", sequenceName = "address_id_seq", allocationSize = 1)
public class Address extends BaseEntity {

  @NotBlank(message = "O nome do endereço é obrigatório")
  @Column(name = "address_name", nullable = false, length = 255)
  private String name;

  @NotNull(message = "O tipo de residência é obrigatório")
  @Valid
  @ManyToOne
  @JoinColumn(name = "residence_type_id", nullable = false)
  private ResidenceType residenceType;

  @NotBlank(message = "O tipo de logradouro é obrigatório")
  @Column(name = "street_type", nullable = false, length = 255)
  private String streetType;

  @NotBlank(message = "O logradouro é obrigatório")
  @Column(name = "street", nullable = false, length = 255)
  private String street;

  @NotBlank(message = "O número do endereço é obrigatório")
  @Column(name = "address_number", nullable = false, length = 10)
  private String addressNumber;

  @NotBlank(message = "O bairro é obrigatório")
  @Column(name = "neighborhood", nullable = false, length = 255)
  private String neighborhood;

  @NotBlank(message = "O CEP é obrigatório")
  @Column(name = "zip_code", nullable = false, length = 15)
  private String zipCode;

  @NotNull(message = "A cidade é obrigatória")
  @Valid
  @ManyToOne
  @JoinColumn(name = "city_id", nullable = false)
  private City city;

  @NotNull(message = "O estado é obrigatório")
  @Valid
  @ManyToOne
  @JoinColumn(name = "state_id", nullable = false)
  private State state;

  @NotNull(message = "O país é obrigatório")
  @Valid
  @ManyToOne
  @JoinColumn(name = "country_id", nullable = false)
  private Country country;

  @ManyToOne
  @JoinColumn(name = "client_id", nullable = false)
  @JsonIgnore
  private Client client;

  @Column(name = "note", length = 255)
  private String note;


  @Column(name = "is_billing_address", nullable = false)
  private boolean isBillingAddress;


  @Column(name = "is_shipping_address", nullable = false)
  private boolean isShippingAddress;
}
