package br.com.fatecmogi.lab_engenharia_software.model.entity;

import jakarta.persistence.*;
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

  @Column(name = "brand_name", nullable = false, length = 50)
  private String brandName;
}
