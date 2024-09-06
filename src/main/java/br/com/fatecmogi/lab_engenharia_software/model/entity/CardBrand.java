package br.com.fatecmogi.lab_engenharia_software.model.entity;

public class CardBrand {
  private int id;
  private String name;

  public CardBrand(String name) {
    this.name = name;
  }

  public CardBrand(int id, String name) {
    this.id = id;
    this.name = name;
  }

  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }
}
