package br.com.fatecmogi.lab_engenharia_software.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "credit_cards")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "card_id"))
@SequenceGenerator(name = "card_seq", sequenceName = "credit_cards_card_id_seq", allocationSize = 1)
public class CreditCard extends BaseEntity {

  @Column(name = "card_number", nullable = false, length = 16)
  private String cardNumber;

  @Column(name = "cardholder_name", nullable = false, length = 255)
  private String cardholderName;

  @Column(name = "security_code", nullable = false, length = 4)
  private String securityCode;

  @ManyToOne
  @JoinColumn(name = "client_id", nullable = false)
  private Client client;

  @ManyToOne
  @JoinColumn(name = "brand_id", nullable = false)
  private CardBrand brand;
}
