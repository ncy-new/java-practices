package Day38;

public class Delete {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,3,5};

        //删掉值为3的数组元素

        /**
         * 逻辑：
         * 1. 数组的长度不可变
         *  - 把非3的按照顺序复制到另一个数组
         *  - 有可能有多个，所以需要统计非3的数量，来设定新数组的长度
         *  - 跳过非3的，然后存储到新的数组，但是不太知道要怎么存
         * 
         * 2. 把这个数组转换到ArrayList然后删除值为3的
         * （用到迭代器和valueOf方法）
         */

        int count = 0 ;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == 3){
                count++;
            }
        }

        int length = arr.length - count ;
        int[] arr1 = new int[length];

        for(int i = 0 , j = 0 ; i < arr.length ; i++){
            if(arr[i] == 3){
                continue;
            }
            arr1[j] = arr[i];
            j++;
        }

        for(int i = 0 ; i < arr1.length ; i++){
            System.out.print(arr1[i]);
        }

    }
}
