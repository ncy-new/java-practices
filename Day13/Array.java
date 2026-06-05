package Day13;

public class Array {
    public static void main(String[] args){
        int[][] yeararr = {
            {22,66,44},
            {77,33,88},
            {25,45,65},
            {11,66,99}
        };

        int yearSum = 0 ;
        for(int i = 0 ; i < yeararr.length ; i++){
            int[] arr = yeararr[i];
            int sum = getSum(arr);
        
        System.out.println("第" + (i+1) + "季度的营业额为" + sum + "万元");
        yearSum = yearSum + sum;
        }
        
        System.out.println("全年的总营业额为" + yearSum + "万元");
    }

    public static int getSum(int[] arr){
        int sum = 0 ;
        for(int i = 0; i < arr.length; i++){
            sum = sum + arr[i];
        }
        return sum;
    }
}
