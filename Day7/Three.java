package Day7;

public class Three {
    public static void main(String []args){
        int count = 0 ;

        int[] arr =  {1,2,3,4,5,6,7,8,9,10};
        for (int i = 0 ; i < arr.length ; i ++){
            if (arr[i] % 3 == 0){

                //i 表示索引
                //arr[i] 表示数组里的每一个元素

                System.out.println(arr[i]);
                count ++ ;
            }
        }
        System.out.println("能被3整除的数字有" + count);
    }
}
