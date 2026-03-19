package ru.vsu.domain;

public class Student extends Person implements WorkingPerson, SampleInterface {
    public static int course = 5;

    private int age = 0;

    @Override
    public void introduce() {
        System.out.println("Меня зовут " + name + ", мне " + age + " лет.");
    }

    public void introduce(String helloString) {

    }

    public static int getCourse() {
        return course;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            return;
        }

        this.age = age;
    }

    @Override
    public void doWork() {
        System.out.println("какаято студенческая работа");
    }

    @Override
    public void walk() {
        System.out.println("Student walk");
    }
}
