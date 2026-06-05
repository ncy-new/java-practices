package Day15.Car;
import java.util.Scanner;
public class carTest {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        Car[] cars = new Car[3];
        for(int i = 0 ; i < cars.length ; i++){
            Car car = new Car();
            cars[i] = getCar(car , sc);
        }

        
        sc.close();

    }

    public static Car getCar(Car car,Scanner sc){

        System.out.println("请输入牌子");
        car.setBrand(sc.next());

        System.out.println("请输入价格");
        car.setPrice(sc.nextInt());

        System.out.println("请输入颜色");
        car.setColor(sc.next());


        return car;
        //我老是忘记return。。。
    }

    
}
