package InheritanceTest;

public class Animal {
    private String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int GetAge() {
        return age;
    }

    public String makeSound() {
        return " ";

    }

    public void sleep() {
        System.out.println("Sleeping...");
    }

}
