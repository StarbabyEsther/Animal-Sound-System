public abstract class Animal {
    String name;
    int age;

    Animal(String name, int age){
        this.name = name;
        this.age = age;
    }
    abstract void makeSound();
    void breathe(){
        System.out.println(this.name + " is breathing" );
    }

    @Override
    public String toString(){
        return "Name: " + name + "\nAge: " + age;
    }
}
