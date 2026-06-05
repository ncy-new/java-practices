package Day38;

public class Arr4 {
    public static void main(String[] args){
        int[] arr = {1,4,5,9,10};
        //把数组所有奇数放前面，偶数放后面,不新建数组

        for(int i = 0 ; i < arr.length ; i++){

            if(arr[i] % 2 == 0){

                for(int j = i + 1 ; j < arr.length ; j++){

                    if(arr[j] % 2 == 1){
                        int temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                
                }
            }
            
        }

        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
        /**
         * 1. 判断奇偶%
         * 2. 修改顺序会用到循环
         * 3. 要怎么调换两者的顺序？冒泡排序？？
         *  - 如果奇数的顺序在偶数后面，就会和最前面的偶数交换位置
         *  - 如果不是奇数，那么标记索引的顺序，然后找到距离最近的奇数，两者交换位置
         *  - 交换后继续冒泡排序
         */
    }
}
