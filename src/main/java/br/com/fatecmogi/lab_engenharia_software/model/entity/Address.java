package br.com.fatecmogi.lab_engenharia_software.model.entity;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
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

  @Valid
  @NotNull(message = "O tipo de residência é obrigatório")
  @ManyToOne
  @JoinColumn(name = "residence_type_id", nullable = false)
  private ResidenceType residenceType;

  @Column(name = "street_type", nullable = false, length = 255)
  private String streetType;

  @Column(name = "street", nullable = false, length = 255)
  private String street;

  @Column(name = "address_number", nullable = false, length = 10)
  private String addressNumber;

  @Column(name = "neighborhood", nullable = false, length = 255)
  private String neighborhood;

  @Column(name = "zip_code", nullable = false, length = 15)
  private String zipCode;

  @ManyToOne
  @JoinColumn(name = "city_id", nullable = false)
  private City city;

  @ManyToOne
  @JoinColumn(name = "state_id", nullable = false)
  private State state;

  @ManyToOne
  @JoinColumn(name = "country_id", nullable = false)
  private Country country;

  @ManyToOne
  @JoinColumn(name = "client_id", nullable = false)
  private Client client;

  @Column(name = "note", length = 255)
  private String note;

  @Column(name = "is_billing_address", nullable = false)
  private boolean isBillingAddress;

  @Column(name = "is_shipping_address", nullable = false)
  private boolean isShippingAddress;
}
