package Day15.Phone;

public class PhoneTest {
    public static void main(String[] args){
        Phone1 p1 = new Phone1();
        Phone1 p2 = new Phone1();
        Phone1 p3 = new Phone1();

        p1.setPrice(1000);
        p2.setPrice(2000);
        p3.setPrice(3000);

        int avg = (p1.getPrice() + p2.getPrice() + p3.getPrice()) / 3 ;
        
        System.out.println("手机的平均价格为" + avg);
    }
}
