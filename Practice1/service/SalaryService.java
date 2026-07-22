package Practice1.service;

import Practice1.model.Department;

public interface SalaryService {
    double calculateFinalSalary(Department department);
    double calculateAnnualSalary(Department department);
}
