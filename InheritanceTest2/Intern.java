package InheritanceTest2;

public class Intern extends Employee {
    String university;
    public Intern(String name, double salary, String department, String university) {
        super(name, salary, department);
        this.university = university;

    }
    public String getUniversity() {
        return university;
    }
    public void setUniversity(String university) {
        this.university = university;
    }

    @Override
    public double calculateBonus(){
        return 200.0;
    }
    @Override
    public String toString(){
        return super.toString() + "| University: " + university;
    }
}

