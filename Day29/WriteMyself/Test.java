package Day29.WriteMyself;

public class Test {
    public static void main(String[] args){

        try{

            int result1 = Devide.devide(10,2);
            System.out.println("结果为" + result1);

            int result2 = Devide.devide(10, 0);
            System.out.println("结果为" + result2);


        }catch(ArithmeticException e){

            System.out.println(e.getMessage());

        }finally{

            System.out.println("结束");

        }
        


    }
}
