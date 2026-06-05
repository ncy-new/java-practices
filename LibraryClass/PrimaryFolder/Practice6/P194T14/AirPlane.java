package LibraryClass.PrimaryFolder.Practice6.P194T14;

public class AirPlane extends Vehicle implements Flyable{

    @Override
    public void takeoff(){
        System.out.println("飞机正在起飞");
    }

    @Override
    public void land(){
        System.out.println("飞机正在着陆");
    }

    @Override
    public void fly(){
        System.out.println("飞机正在飞行");
    }

    
    
}
