package iuh.fit.se.lab06.example4;

public class Address {
    private String street;
    private String city;
    private String country;

    public void setStreet(String street) { this.street = street; }
    public void setCity(String city) { this.city = city; }
    public void setCountry(String country) { this.country = country; }

    @Override
    public String toString() {
        return street + ", " + city + ", " + country;
    }
}
