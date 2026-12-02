package org.day11.sep30;

public class Company_Static {

    static int age = 32;

    public static void empAge() {

        int age = 26;

        System.out.println("Local Age : " + age);
    }

    public static void main(String[] args) {

        empAge();

        System.out.println("Static Age : " + Company_Static.age);
    }
}