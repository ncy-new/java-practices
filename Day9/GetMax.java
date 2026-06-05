package Day9;

public class GetMax {
    public static void main(String []args){
        int max = getMax(1,2,3);
        System.out.println(max);
    }
    public static int getMax(int a , int b ,int c){
        int maxNum = (a > b ? a : b);
        maxNum = (maxNum > c ? maxNum : c);
        return maxNum ;
    }
    
}
