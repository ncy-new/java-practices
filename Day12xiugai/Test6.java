package Day12xiugai;
import java.util.Scanner;
public class Test6 {
    public static void main(String []args){

       System.out.println("请输入密码") ;
       Scanner sc = new Scanner(System.in);
       int num = sc.nextInt();
       int[] arr = getArr(num);
       int result = getResult(arr);

       System.out.println("加密后的密码为" + result);

       sc.close();

    }
    //1.输入密码存储密码

    public static int[] getArr(int num){
        int temp = num; 
        int count = 2 ;
        for( ; num / 10 != 0 ; count++){
            num = num / 10 ;
        }
        
        int[] arr = new int[count];
        for(int i = 0 ; i < count ; i++){
            arr[i] =(( temp % 10 ) + 5) % 10;
            temp = temp / 10 ;
        }
        return arr ;
    }
    //2.加密 加五取余


    public static int getResult(int[] arr){
        int result = 0 ;
        for(int i = 0 ; i < arr.length ; i++){
            result = result * 10 + arr[i] ;
        }
        return result ;
    }

    //3.反转顺序,得到一串新数字，都相加

    
}
