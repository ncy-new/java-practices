package Day29.WriteMyself;

public class Devide {
    
    public static int devide(int a ,int b){

        if(b == 0){

            ArithmeticException e = new ArithmeticException("b不能为0");

            throw e;

            //简洁写法：throw new ArithmeticException("b不能为0");

        }else{

            return (a/b);

        }
    }

        
}
