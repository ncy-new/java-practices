package LibraryClass.PrimaryFolder.Practice6.P194T14;

public class Superman extends Animal implements Flyable{
    @Override
    public void takeoff(){
        System.out.println("超人正在起飞");
    }

    @Override
    public void land(){
        System.out.println("超人正在着陆");
    }

    @Override
    public void fly(){
        System.out.println("超人正在飞行");
    }


    @Override
    public void eat(){
        System.out.println("超人正在吃饭");
    }


    public void leapBuilding(){
        System.out.println("在建筑物间跳跃");
    }

    public void stopBullet(){
        System.out.println("见义勇为");
    }
}
