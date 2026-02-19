package CoreModel;

import Functions.AdminOrExpel;

public class Principal extends Staff implements AdminOrExpel {

    String number;

    public Principal(String name, int age, int id, String staffNumber, String number) {
        super(name, age, id, staffNumber);
        this.number = number;
    }

    @Override
    public void admitStudents(String regNumber) {

        System.out.println("Student with the Registration Number " + regNumber + "has been admitted");
    }

    @Override
    public void expelStudents(String regNumber) {
        System.out.println("Student with the Registration Number " + regNumber + "has been expelled");
    }


}
