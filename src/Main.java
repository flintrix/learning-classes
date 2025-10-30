import animals.Animal;
import animals.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Animal dog = new Dog("Buddy");
        Animal cat = new Cat("Mittens");
        Animal cow = new Cow("Bessie");
        Animal bird = new Animal("theobald");

        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(dog);
        animals.add(cat);
        animals.add(cow);
        animals.add(bird);
        for (Animal a : animals){
            a.speak();
        }
    }
}