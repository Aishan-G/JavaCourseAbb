package InheritanceTest;

public class Cat extends Animal {

    private boolean isInDoor;// evde yasayir?

    public Cat(String name, int age, boolean isInDoor) {
        super(name, age);
        this.isInDoor = isInDoor;
    }

    public boolean isInDoor() {
        return isInDoor; }

    @Override
    public String makeSound() {
        return "Miyav!";

    }
}
