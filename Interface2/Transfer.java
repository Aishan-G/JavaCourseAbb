package Interface2;

public class Transfer implements Operation, Auditable{
    @Override
    public void run() {
        System.out.println("Transfer icra edilir");
    }


}
