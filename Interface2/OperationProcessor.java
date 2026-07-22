package Interface2;

public class OperationProcessor {
    public void process(Operation operation) {

        if (operation instanceof Auditable) {
            System.out.println("Audit start: "
                    + operation.getClass().getSimpleName());

            operation.run();

            System.out.println("Audit finished: "
                    + operation.getClass().getSimpleName());

        } else {
             operation.run();
        }
    }
}
