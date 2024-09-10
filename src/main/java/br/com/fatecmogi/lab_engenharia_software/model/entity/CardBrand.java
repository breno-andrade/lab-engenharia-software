package br.com.fatecmogi.lab_engenharia_software.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "card_brands")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@AttributeOverride(name = "id", column = @Column(name = "brand_id"))
@SequenceGenerator(name = "brand_seq", sequenceName = "card_brands_brand_id_seq", allocationSize = 1)
public class CardBrand extends BaseEntity {

  @NotBlank(message = "A bandeira do cartão é obrigatória")
  @Column(name = "brand_name", nullable = false, length = 50)
  private String name;
}
