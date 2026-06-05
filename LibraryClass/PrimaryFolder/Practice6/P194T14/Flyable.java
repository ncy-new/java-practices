package LibraryClass.PrimaryFolder.Practice6.P194T14;

public interface Flyable {

    default public void takeoff(){
        System.out.println("正在起飞");
    }

    default public void land(){
        System.out.println("正在着陆");
    }

    default public void fly(){
        System.out.println("正在飞行");
    }

}
