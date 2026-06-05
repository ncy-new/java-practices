package LibraryClass.PrimaryFolder.Practice6.P194T14;

public class Bird extends Animal implements Flyable{

    @Override
    public void takeoff(){
        System.out.println("鸟正在起飞");
    }

    @Override
    public void land(){
        System.out.println("鸟正在着陆");
    }

    @Override
    public void fly(){
        System.out.println("鸟正在飞行");
    }


    public void buildNest(){
        System.out.println("鸟正在筑巢");
    }

    public void layEggs(){
        System.out.println("鸟正在孵蛋");
    }

    
    @Override
    public void eat(){
        System.out.println("鸟正在吃");
    }


}
