package CoreModel;

public class Student extends Person{

    String regNumber;

    public Student(String name, int age, int id, String regNumber) {
        super(name, age, id);
        this.regNumber = regNumber;
    }

    public String getRegNumber() {
        return regNumber;
    }
}
