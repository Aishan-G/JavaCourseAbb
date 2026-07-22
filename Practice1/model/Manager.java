package Practice1.model;

public class Manager extends Employee {
    public Manager(String id, String name, double salary, double bonus) {
        super(id, name, salary, 0.15);
    }
}
