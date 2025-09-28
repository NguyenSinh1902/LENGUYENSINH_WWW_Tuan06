package iuh.fit.se.lab06.example4;

import java.util.List;

public class Person {
    private String name;
    private int age;
    private List<Address> addresses;
    private List<String> emails;

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setAddresses(List<Address> addresses) { this.addresses = addresses; }
    public void setEmails(List<String> emails) { this.emails = emails; }

    @Override
    public String toString() {
        return "Person [name=" + name + ", age=" + age + ", addresses=" + addresses + ", emails=" + emails + "]";
    }
}
