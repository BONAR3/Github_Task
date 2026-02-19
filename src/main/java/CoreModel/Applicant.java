package CoreModel;

public class Applicant extends Person{

    String regNumber;

    public Applicant(String name, int age, int id, String regNumber) {
        super(name, age, id);
        this.regNumber = regNumber;
    }
}
