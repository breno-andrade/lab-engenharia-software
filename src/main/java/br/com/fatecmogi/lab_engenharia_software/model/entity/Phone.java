package br.com.fatecmogi.lab_engenharia_software.model.entity;

public class Phone {
  private int id;
  private String number;
  private PhoneType type;

  public Phone(String number, PhoneType type) {
    this.number = number;
    this.type = type;
  }

  public Phone(int id, String number, PhoneType type) {
    this.id = id;
    this.number = number;
    this.type = type;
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

  public PhoneType getType() {
    return type;
  }

  public void setType(PhoneType type) {
    this.type = type;
  }
}
