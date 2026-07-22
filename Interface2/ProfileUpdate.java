package Interface2;

public class ProfileUpdate implements Operation , Auditable{
    @Override
    public void run() {
        System.out.println("Profile Update icra edilir");

    }
}
