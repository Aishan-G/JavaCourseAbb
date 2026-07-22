package InheritanceTest;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Animal> animals = new ArrayList<>();

        animals.add(new Dog("Rex", 5, "Alman"));
        animals.add(new Cat("Mirnav", 3, true));
        animals.add(new Bird("Qarga", 2, true));

        for(Animal a : animals) {
            System.out.println("Name: " + a.getName() + " Sound: " + a.makeSound());

            //hansi classa aid oldugunu yoxlayir
            if (a instanceof Cat) {       // Cat-dırmı?
                Cat cat = (Cat) a;        // Animal → Cat-a çevirirsən
                System.out.println("Can fly: " + cat.isInDoor());           // indi çağıra bilərsən
            }
            if (a instanceof Bird) {
                Bird bird = (Bird) a;
                System.out.println("Can fly: " + bird.canFly());
            }
        }

    }
}
