package OOPII1;

class MainPayment {
    public static void main(String[] args) {

        System.out.println("--- Komissiya Hesablama ---\n");

        Payment[] payments = {
                new AzipsPayment(250.00, "TRX-AZ-001"),
                new AzipsPayment(1500.00, "TRX-AZ-002"),
                new XohksPayment(40.00, "TRX-XH-001"),
                new XohksPayment(800.00, "TRX-XH-002"),
                new TransitPayment(80.00, "TRX-TR-001"),
                new TransitPayment(350.00, "TRX-TR-002"),
                new TransitPayment(3000.00, "TRX-TR-003"),
                new InternalTransferPayment(5000.00, "TRX-IN-001"),
        };

        for (Payment p : payments) {
            System.out.println(p);
        }
    }
}
