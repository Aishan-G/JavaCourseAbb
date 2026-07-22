package Practice1.service.impl;

import Practice1.model.Department;
import Practice1.service.SalaryService;

public class SalaryServiceImpl implements SalaryService {
    @Override
    public double calculateFinalSalary(Department department) {
        double baseSalary =  department.getEmployee().getSalary() * department.getEmployee().getBonus();
        double discountBonus = department.getEmployee().getBonus() * department.getDiscount();
        return baseSalary - discountBonus;
    }
    @Override
    public double calculateAnnualSalary(Department department){
        return 0;
    }
}
