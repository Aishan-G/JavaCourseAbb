package Interface2;

public class Main {
    public static void main(String[] args) {

        OperationProcessor processor = new OperationProcessor();

        processor.process(new Transfer ());
        processor.process(new LoanPayment());
        processor.process(new ProfileUpdate());

        processor.process(new BalanceCheck());
    }
}
