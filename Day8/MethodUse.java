package Day8;

public class MethodUse {
    public static void main(String []args){

        //int result = getSum(1,2,3);
        //System.out.println(result);
        System.out.println(getSum(1,2,3));
    }
    public static int getSum(int num1,int num2,int num3){
        int sum = num1 + num2 + num3 ;
        System.out.println(sum);
        return sum ;
    }
}
