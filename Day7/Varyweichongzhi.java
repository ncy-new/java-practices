package Day7;

public class Varyweichongzhi {
    public static void main(String []args){
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int num = 0;
        for (int i = 0 ; i < arr.length ; i++){
            if (arr[i] % 2 == 1){
                num = arr[i]* 2;
            } else {
                num = arr[i]/2;
            }
            System.out.println(num);
        }
    }
}
