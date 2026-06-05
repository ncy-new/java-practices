package Day31.IoPractice;

public class Test {
    public static void main(String[] args){

        Lock lock = new Lock();

        for(int i = 0 ; i < 3 ; i++ ){
            
            new Thread(new A(lock)).start();
            new Thread(new B(lock)).start();
        
        }
    }
}
