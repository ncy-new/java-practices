package LibraryClass.PrimaryFolder.Practice6.P194T14;

public class Test {
    public static void main(String[] args) {
        AirPlane p = new AirPlane();
        p.takeoff();
        p.land();
        p.fly();

        Bird b = new Bird();
        b.takeoff();
        b.land();
        b.fly();
        b.eat();

        b.buildNest();
        b.layEggs();

        Superman s = new Superman();
        s.takeoff();
        s.land();
        s.fly();
        s.eat();

        s.leapBuilding();
        s.stopBullet();

    }
}
