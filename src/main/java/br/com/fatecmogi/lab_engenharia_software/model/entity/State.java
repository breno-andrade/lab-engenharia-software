package br.com.fatecmogi.lab_engenharia_software.model.entity;

public class State {
  private int id;
  private String name;

  public State(String name) {
    this.name = name;
  }

  public State(int id, String name) {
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
