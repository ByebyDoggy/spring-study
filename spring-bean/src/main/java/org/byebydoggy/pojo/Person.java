package org.byebydoggy.pojo;

import java.util.List;

public class Person {
    private String name;

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public void setPhones(List<String> phones) {
        this.phones = phones;
    }

    public void setEmails(String[] emails) {
        this.emails = emails;
    }

    public Address getAddress() {
        return address;
    }

    public List<String> getPhones() {
        return phones;
    }

    public String[] getEmails() {
        return emails;
    }

    private int age;
    private Address address;
    private List<String> phones;
    private String[] emails;

    public Person() {
    }
}
