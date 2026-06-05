package Day38;

public class Arr2 {
    public static void main(String[] args){
        int[] arr = {2,4,6,8,10};
        //找出数组中第二大的数

        //1. 找到最大的 2. 找到比比其他的大的同时比最大的小一个的
        int max = arr[0];
        for(int i = 0 ; i < arr.length ; i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }

        int max2 = arr[0] ;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] != max){
                if(max2 < arr[i]){
                    max2 = arr[i];
                }
                
            }
        }

        System.out.println("第二大的数为" + max2);
    }
}
