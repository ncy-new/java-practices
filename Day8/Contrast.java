package Day8;

public class Contrast {
    public static void main(String []args){
        int area1 = compare(1,2);
        int area2 = compare(3,4);

        if (area1 > area2){
            System.out.println("第一个长方形更大");
        }else{
            System.out.println("第二个长方形更大");
        }
    }
    public static int compare(int num1,int num2){
        int square = num1 * num2 ;
        System.out.println(square);
        return square;
    }
}
