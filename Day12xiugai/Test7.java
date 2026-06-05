package Day12xiugai;
import java.util.Scanner;
public class Test7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入加密后的密码");
        int password = sc.nextInt();
        int length = getLength(password);
        int[] arr = getArr(length, password);
        int[] newArr = getNewArr(arr);
        int newPassword = getPassword(newArr);
        System.out.println("原来的密码为" + newPassword);

        sc.close();
    }

    //解密

    //1.获取密码长度
    public static int getLength(int password){
        int temp = password;
        int length = 1;
        for(int i = 1 ; temp !=0 ; i++){
            temp = temp / 10;
            length = i ;
        }
        return length ;
    }

    //2.存新数组
    public static int[] getArr(int length,int password){
        int[] arr = new int[length];
        int temp = password ;
        for(int i = 0 ; i < arr.length ; i++){
            arr[i] = temp % 10 ;
            temp = temp/10 ;
        }
        return arr;
    }

    //3.反转顺序上一步已经做过了，因为取余是从个位开始

    //4.解密 5以上的和5以下的分类讨论
    //01234正常转换 56789不正常转换
    //56789        01234
    public static int[] getNewArr(int[] arr){
        int[] newArr = new int[arr.length];
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] > 4 && arr[i] < 10){
                newArr[i] = arr[i] - 5 ;
            }else{
                newArr[i] = arr[i] + 5 ;
            }
        }
        return newArr ;
    }

    //5.数字拼接
    public static int getPassword(int[] newArr){
        int newPassword = 0 ;
        for(int i = 0 ; i < newArr.length ; i++){
            newPassword = newPassword * 10 + newArr[i];
        }
        return newPassword;
    }
    
}
