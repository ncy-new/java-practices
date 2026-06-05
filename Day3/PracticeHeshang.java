package Day3;
import java.util.Scanner;

public class PracticeHeshang {
    public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    int a = 150 ;
    int b = 210 ; 
    int c = 165 ;
    int result = a > b ? a : b ;
    int result2 = result > c ? result : c ;
    System.out.println(result2);
    sc.close();
    }
}
