package br.com.fatecmogi.lab_engenharia_software.model.entity;

public class CreditCard {
  private int id;
  private String number;
  private String holderName;
  private String cvv;
  private CardBrand cardBrand;

  public CreditCard(String number, String holderName, String cvv, CardBrand cardBrand) {
    this.number = number;
    this.holderName = holderName;
    this.cvv = cvv;
    this.cardBrand = cardBrand;
  }

  public CreditCard(int id, String number, String holderName, String cvv, CardBrand cardBrand) {
    this.id = id;
    this.number = number;
    this.holderName = holderName;
    this.cvv = cvv;
    this.cardBrand = cardBrand;
  }

  public int getId() {
    return id;
  }

  public String getNumber() {
    return number;
  }

  public void setNumber(String number) {
    this.number = number;
  }

  public String getHolderName() {
    return holderName;
  }

  public void setHolderName(String holderName) {
    this.holderName = holderName;
  }

  public String getCvv() {
    return cvv;
  }

  public void setCvv(String cvv) {
    this.cvv = cvv;
  }

  public CardBrand getCardBrand() {
    return cardBrand;
  }

  public void setCardBrand(CardBrand cardBrand) {
    this.cardBrand = cardBrand;
  }
}
