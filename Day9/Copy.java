package Day9;

public class Copy {
    public static void main(String []args){
        int[] arr = {1,2,3,4,5,6,7,8,9};

        int[] copyArr = copyOfRange(arr,3,7);
        for (int c = 0 ; c < copyArr.length ; c++){
            int num = copyArr[c];
            System.out.print(num + " ");
        }
        
    }
    public static int[] copyOfRange(int[] arr ,int from , int to){
        //int后加括号表示数组数据类型

        int[] brr = new int[to-from];
        int index = 0 ;
        //制造一个新的索引来作为新数组的索引
        for (int i = from ; i < to ; i++){
            brr[index] = arr[i];
            index++;
            
        }
        return brr;
    }
}
