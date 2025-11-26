class Animall {
    void eat() { System.out.println("AnimalA is eating..."); }
}

interface WalkableA { void walk(); }
interface SleepableA { void sleep(); }

class DogA extends Animall implements WalkableA, SleepableA {
    public void walk() { System.out.println("DogA is walking..."); }
    public void sleep() { System.out.println("DogA is sleeping..."); }
}

interface LivingBeingA { void breathe(); }
interface HumanA extends LivingBeingA { void think(); }

class PersonA implements HumanA {
    public void breathe() { System.out.println("PersonA is breathing..."); }
    public void think() { System.out.println("PersonA is thinking..."); }
}

interface A1 { void methodA(); }
interface B1 { void methodB(); }
interface C1 extends A1, B1 { void methodC(); }

class DemoA implements C1 {
    public void methodA() { System.out.println("Inside method A"); }
    public void methodB() { System.out.println("Inside method B"); }
    public void methodC() { System.out.println("Inside method C"); }
}

public class CombinedDemo {
    public static void main(String[] args) {
        DogA d = new DogA();
        d.eat(); d.walk(); d.sleep();

        PersonA p = new PersonA();
        p.breathe(); p.think();

        DemoA obj = new DemoA();
        obj.methodA(); obj.methodB(); obj.methodC();
    }
}
