package InheritanceTest2;

public class Developer extends Employee {

    String programmingLanguage;
    public Developer (String name, double salary, String department,  String programmingLanguage) {
        super(name, salary, department);
        this.programmingLanguage = programmingLanguage;

    }
    public String getProgrammingLanguage() {
        return programmingLanguage;
    }
    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public double calculateBonus(){
       return salary*0.15;
    }
@Override
    public String toString(){
        return super.toString() + "| Programming Language: " + programmingLanguage;
}

}
