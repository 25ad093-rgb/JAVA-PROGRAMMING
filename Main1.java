
class Animal {
    void eat() {
        System.out.println("Animals can eat");
    }
}

// Child class 1
class Dog extends Animal {
    void bark() {
        System.out.println("Dog can bark");
    }
}

// Child class 2
class Cat extends Animal {
    void meow() {
        System.out.println("Cat can meow");
    }
}

// Main class
public class Main1{
    public static void main(String[] args) {

        Dog d = new Dog();
        d.eat();
        d.bark();

        Cat c = new Cat();
        c.eat();
        c.meow();
    }
}
