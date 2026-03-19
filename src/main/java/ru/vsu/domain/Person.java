package ru.vsu.domain;

public class Person extends Human{

    protected String name;

    public void introduce() {
        System.out.println("Person name is " + name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person [name=" + name + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Person)) {
            return false;
        }

        Person anotherPerson = (Person) obj;
        if (this.name.equals(anotherPerson.name)) {
            return true;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public void walk() {
        System.out.println("Person walk");
    }
}
