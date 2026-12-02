package org.day11.sep30;

public class Company_Private {

    private void empName() {
        System.out.println("Employee Name is Rooban");
    }

    private void empId() {
        System.out.println("Employee Id is 007");
    }

    public static void main(String[] args) {

        Company_Private cmp = new Company_Private();

        cmp.empName();
        cmp.empId();
    }
}