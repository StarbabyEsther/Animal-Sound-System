public class Main {
    public static void main(String[] args) {
        Dog dog1 = new Dog("Bobby", 3);
        Cat cat1 = new Cat("Riley", 4);
        Bird bird1 = new Bird("Pen", 2);

        dog1.makeSound();
        cat1.makeSound();
        bird1.makeSound();

        dog1.breathe();
        cat1.breathe();
        bird1.breathe();

        System.out.println(dog1);
        System.out.println(cat1);
        System.out.println(bird1);

    }
}