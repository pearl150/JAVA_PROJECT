class Animal {
    void eat() { System.out.println("Animal is eating..."); }
}

interface Walkable { void walk(); }
interface Sleepable { void sleep(); }

class Dog extends Animal implements Walkable, Sleepable {
    public void walk() { System.out.println("Dog is walking..."); }
    public void sleep() { System.out.println("Dog is sleeping..."); }
}

interface LivingBeing { void breathe(); }
interface Human extends LivingBeing { void think(); }

class Person implements Human {
    public void breathe() { System.out.println("Person is breathing..."); }
    public void think() { System.out.println("Person is thinking..."); }
}

interface A { void methodA(); }
interface B { void methodB(); }
interface C extends A, B { void methodC(); }

class Demo implements C {
    public void methodA() { System.out.println("Inside method A"); }
    public void methodB() { System.out.println("Inside method B"); }
    public void methodC() { System.out.println("Inside method C"); }
}

public class CombinedDemo {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat(); d.walk(); d.sleep();

        Person p = new Person();
        p.breathe(); p.think();

        Demo obj = new Demo();
        obj.methodA(); obj.methodB(); obj.methodC();
    }
}