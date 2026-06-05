package Day44;

public class Dog extends Animal{
    int i = 0;
    @Override
    public void eat(){
        System.out.println("dog eat");
    }

    @Override
    public void sleep(){
        System.out.println("dog sleep");
    }
}
