package br.com.fatecmogi.lab_engenharia_software.model.entity;

public class Address {
   private int id;
   private String residenceTupe;
   private String streetType;
   private String streetName;
   private String number;
   private String neighborhood;
   private String zipCode;
   private City city;
   private State state;
   private Country country;
   private String note;
   private boolean isBilling;
   private boolean isShipping;

   public Address(String residenceTupe, String streetType, String streetName, String number, String neighborhood, String zipCode, City city, State state, Country country, String note, boolean isBilling, boolean isShipping) {
      this.residenceTupe = residenceTupe;
      this.streetType = streetType;
      this.streetName = streetName;
      this.number = number;
      this.neighborhood = neighborhood;
      this.zipCode = zipCode;
      this.city = city;
      this.state = state;
      this.country = country;
      this.note = note;
      this.isBilling = isBilling;
      this.isShipping = isShipping;
   }

    public int getId() {
        return id;
    }

    public String getResidenceTupe() {
        return residenceTupe;
    }

    public void setResidenceTupe(String residenceTupe) {
        this.residenceTupe = residenceTupe;
    }

    public String getStreetType() {
        return streetType;
    }

    public void setStreetType(String streetType) {
        this.streetType = streetType;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public void setNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public boolean isBilling() {
        return isBilling;
    }

    public void setBilling(boolean billing) {
        isBilling = billing;
    }

    public boolean isShipping() {
        return isShipping;
    }

    public void setShipping(boolean shipping) {
        isShipping = shipping;
    }
}
