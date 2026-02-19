package CoreModel;

public class Teachers extends Staff{

    String subject;


    public Teachers(String name, int age, int id, String staffNumber, String subject) {
        super(name, age, id, staffNumber);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }
}
