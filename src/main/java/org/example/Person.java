package org.example;

public class Person {
    private String name;
    private int age;
    private boolean active;
    private String city;

    public Person(String name, int age, boolean active, String city) {
        this.name = name;
        this.age = age;
        this.active = active;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean isActive() {
        return active;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", active=" + active +
                ", city='" + city + '\'' +
                '}';

    }
}
