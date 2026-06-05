package Day31.Calculator;

public class Test{
    public static void main(String[] args){

        Add result1 = (a, b) -> a + b ;
        Minus result2 = (a, b) ->  a - b ;

        int sum = result1.add(1, 2);
        int diff = result2.minus(2, 1);

        System.out.println(sum);
        System.out.println(diff);
    }    
}
