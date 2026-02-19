package CoreModel;

abstract public class Staff extends Person{

    private String staffNumber;

    public Staff(String name, int age, int id, String staffNumber) {
        super(name, age, id);
        this.staffNumber = staffNumber;
    }

    public String getStaffNumber() {
        return staffNumber;
    }
}
