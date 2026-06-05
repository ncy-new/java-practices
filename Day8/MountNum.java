package Day8;

public class MountNum {
    public static void main(String []args){
        int[] arr = {2,1,3,5,4};
        int sum = 0 ;
        for (int i = 0 ; i < arr.length ; i++){
            sum = sum * 10 + arr[i];
        }
        System.out.println(sum);
    }
    //每次乘10再相加会简单很多
}
