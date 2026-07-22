package Lab8.model.customer;

import Lab8.model.loan.Loan;

public abstract class Customer {
    private String id;
    protected String name;
    protected Loan loan;
    protected double discount;

    public Customer(String id, String name, Loan loan ) {
        this.id = id;
        this.name = name;
        this.loan = loan;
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

    public Loan getLoan() {
        return loan;
    }

    public void setLoan(Loan loan) {
        this.loan = loan;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public abstract double getDiscount();
}
