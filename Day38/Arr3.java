package Day38;

public class Arr3 {
    public static void main(String[] args){
        int[] arr = {2,4,6,8,10};
        //判断数组是否有重复元素
        //提示：双重循环

        boolean signal = false ;

        for(int i = 0 ; i < arr.length ; i++){
            int count = 0;
            for(int j = 0 ; j < arr.length ; j++){
                if(arr[i] == arr[j]){
                    count ++;
                }
            }
            if(count == 2){
                signal = true ;
                break;
            }
        }

        System.out.println("是否重复" + signal);

    }
}
