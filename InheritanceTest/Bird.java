package InheritanceTest;

public class Bird extends Animal{

    private boolean canFly; //uca bilir?

    public Bird(String name, int age, boolean canFly) {
        super(name, age);
        this.canFly = canFly;
    }

    public boolean canFly() {
        return canFly; }

    @Override
    public String makeSound(){
        return "Cik cik!";
    }

}

