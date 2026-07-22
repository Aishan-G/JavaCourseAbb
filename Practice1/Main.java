package Practice1;

import Practice1.model.Department;
import Practice1.model.Employee;
import Practice1.service.SalaryService;
import Practice1.service.impl.SalaryServiceImpl;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SalaryService salaryService = new SalaryServiceImpl();

        Employee employee1 = new Employee("E-01", "Aishan Gardashova", 1000.0, 0.15);
        Employee employee2 = new Employee("E-02", "Gulshan Gardashova", 2000.0, 0.1);

        Department department1 = new Department("D-01", "IT", employee1, 0.03);
        Department department2 = new Department("D-02", "Sales", employee2, 0.01);

        List<Department> departments = new ArrayList<>();
        departments.add(department1);
        departments.add(department2);
        List<Employee> employee = new ArrayList<>();
        employee.add(employee1);
        employee.add(employee2);

        for (Department department : departments) {
            double calculateFinalSalary = salaryService.calculateFinalSalary(department);
            System.out.println("Isci: " + department.getEmployee().getName()
                    + " | Departament: " + department.getName()
                    + " | Salary: " + calculateFinalSalary);
        }

    }
}
