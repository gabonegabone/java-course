package ru.vsu.domain;

public interface WorkingPerson {

    int workCount = 100;

    void doWork();

    default void doConstantWork() {
        System.out.println("какая то стандартная работа");
    }
}
