package Day38;

public class Turn {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        /**
        int[] newArr = new int[arr.length];

        for(int i = 0, j = arr.length; i < arr.length ; i++, j--){
            newArr[j] = arr[i];
        }
            */

        //错题整理哦

        for(int i = 0 , j = (arr.length-1)-i ; i <= arr.length/2; i++, j--){
            int temp ;
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i]);
        }
    }
}

/**笔记：
 * 1. 设置临时变量暂存数组的交换的数据
 * 2. 交换的逻辑，不管数组长度是奇数还是偶数就只需要二分，因为奇数的中间那个数本来就不需要交换
 * 3. 不要忘了循环前加一后减一
 */
