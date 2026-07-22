package InheritanceTest2;

public class Manager extends Employee {
    int teamSize;

    public Manager(String name, double salary, String department,int teamSize) {
        super(name, salary, department);
        this.teamSize = teamSize;

    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }

    @Override
    public double calculateBonus(){
        return salary*0.2 + teamSize *100;
    }

    @Override
    public String toString(){
        return super.toString() + "| Team Size: " + teamSize;
    }

}
