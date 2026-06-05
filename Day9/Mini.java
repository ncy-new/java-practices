package Day9;

public class Mini {
    public static void main(String []args){
        double result = comparison(0.1,0.2);
        System.out.println(result);
    }
    public static double comparison(double num1, double num2){
        if (num1 < num2){
            return num1 ;
        } else {
            return num2 ;
        }
    }
}
