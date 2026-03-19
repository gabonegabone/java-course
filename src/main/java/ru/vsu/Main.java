package ru.vsu;

import ru.vsu.domain.*;

public class Main {

    public static void main(String[] args) {
        System.out.println(DayOfWeek.TUESDAY == DayOfWeek.MONDAY);
        System.out.println(DayOfWeek.MONDAY == DayOfWeek.MONDAY);
    }
}