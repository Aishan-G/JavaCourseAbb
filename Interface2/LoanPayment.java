package Interface2;

public class LoanPayment implements Operation , Auditable{
    @Override
    public void run() {
        System.out.println("Loan Payment icra edilir");
    }
}
