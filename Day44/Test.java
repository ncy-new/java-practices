package Day44;

public class Test {
    public static void main(String[] args){
        Flyable g = new Bird();
        g.fly();

        Animal a = new Dog();
        a.sleep();
        a.eat();
        System.out.println(a.i);
    }
    
}
