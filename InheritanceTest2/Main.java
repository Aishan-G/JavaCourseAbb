package InheritanceTest2;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("Gulshan", 1000.0,"HR");
        Manager m1 = new Manager("Nurkhan", 500.0,"HR", 4);
        Developer d1= new Developer("Aishan", 1500.0, "IT", "Java");
        Intern i1 = new Intern("Elshan", 200.0,"IT", "ADNSU");

        System.out.println(e1);
        System.out.println(m1);
        System.out.println(d1);
        System.out.println(i1);

    }

}
