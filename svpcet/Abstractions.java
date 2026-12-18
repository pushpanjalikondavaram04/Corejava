package svpcet;

abstract class Animal1 {
	abstract void sound();
    void eat() {
        System.out.println("Animal is eating");
    }
}
class Dog2 extends Animal1 {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}
class Cat2 extends Animal1 {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}
public class Abstractions {
    public static void main(String[] args) {
        Dog2 a = new Dog2();
        a.sound();
        a.eat(); 
        Cat2 c = new Cat2();
        c.sound();
    }
}