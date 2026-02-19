package CoreModel;

public class NonAcademicStaff extends Staff{

    String role;

    public NonAcademicStaff(String name, int age, int id, String staffNumber, String role) {
        super(name, age, id, staffNumber);
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}
