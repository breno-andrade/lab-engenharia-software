package br.com.fatecmogi.lab_engenharia_software.model.entity;

public class PhoneType {
  private int id;
  private String name;

  public PhoneType(String name) {
    this.name = name;
  }

  public PhoneType(int id, String name) {
    this.id = id;
    this.name = name;
  }

  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }
}
