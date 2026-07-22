package Practice1.model;

public class Department {
    private String id;
    private String name;
    protected Employee employee;
    protected double discount;

    public Department(String id, String name, Employee employee, double discount){
        this.id = id;
        this.name = name;
        this.employee = employee;
        this.discount = discount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
}
