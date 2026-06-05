package Day13Homework.Pet;

public class PetTest {
    public static void main(String[] args){
        Cat c = new Cat();
        Dog d = new Dog();

        c.setColor("黄色");
        c.setBreed("小橘猫");
        c.eat();
        c.catchMouse();

        d.setColor("雪白色");
        d.setBreed("无敌博美犬");
        d.eat();
        d.lookHome();
    }
}
