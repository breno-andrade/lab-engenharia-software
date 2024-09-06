package br.com.fatecmogi.lab_engenharia_software.model.entity;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Date;

public class Client {
  private int id;
  private String fullName;
  private Gender gender;
  private Date birthDate;
  private CPF cpf;
  private String email;
  private String password;
  private Phone phone;
  private ArrayList<Address> addresses = new ArrayList<Address>();
  private ArrayList<CreditCard> creditCards = new ArrayList<CreditCard>();

  private Client(String fullName, Gender gender, Date birthDate, CPF cpf, String email, String password, Phone phone) {
    this.fullName = fullName;
    this.gender = gender;
    this.birthDate = birthDate;
    this.cpf = cpf;
    this.email = email;
    this.password = password;
    this.phone = phone;
  }

  public Client(String fullName, Gender gender, Date birthDate, CPF cpf, String email, String password, Phone phone, ArrayList<Address> addresses, ArrayList<CreditCard> creditCards) {
    this(fullName, gender, birthDate, cpf, email, password, phone);
    this.addresses = addresses;
    this.creditCards = creditCards;
  }

  public Client(int id, String fullName, Gender gender, Date birthDate, CPF cpf, String email, String password, Phone phone, ArrayList<Address> addresses, ArrayList<CreditCard> creditCards) {
    this(fullName, gender, birthDate, cpf, email, password, phone);
    this.id = id;
    this.addresses = addresses;
    this.creditCards = creditCards;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  public Gender getGender() {
    return gender;
  }

  public void setGender(Gender gender) {
    this.gender = gender;
  }

  public Date getBirthDate() {
    return birthDate;
  }

  public void setBirthDate(Date birthDate) {
    this.birthDate = birthDate;
  }

  public CPF getCpf() {
    return cpf;
  }

  public void setCpf(CPF cpf) {
    this.cpf = cpf;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public Phone getPhone() {
    return phone;
  }

  public void setPhone(Phone phone) {
    this.phone = phone;
  }

  public ArrayList<Address> getAddresses() {
    return addresses;
  }

  public void setAddresses(ArrayList<Address> addresses) {
    this.addresses = addresses;
  }

  public ArrayList<CreditCard> getCreditCards() {
    return creditCards;
  }

  public void setCreditCards(ArrayList<CreditCard> creditCards) {
    this.creditCards = creditCards;
  }
}
