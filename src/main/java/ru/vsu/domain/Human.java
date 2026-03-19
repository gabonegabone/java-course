package ru.vsu.domain;

public abstract class Human {

    protected String hairColor;

    public String getHairColor() {
        return hairColor;
    }

    public abstract void walk();
}
