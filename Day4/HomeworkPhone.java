package Day4;

public class HomeworkPhone {
    public static void main(String []args){
        double price = 7988;
        int twice = 1500;
        double way1 = price - twice ;
        double way2 = price * 0.8 ;
        if (way1 < way2){
            System.out.println("不以旧换新");
        } else {
            System.out.println("要以旧换新");
        }
    }
}
