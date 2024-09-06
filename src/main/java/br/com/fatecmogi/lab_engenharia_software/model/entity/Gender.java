package br.com.fatecmogi.lab_engenharia_software.model.entity;

public class Gender {
  private int id;
  private String name;

  public Gender(String name) {
    this.name = name;
  }

  public Gender(int id, String name) {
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
