package Day33.AccountsPractice;

public class Test {
    public static void main(String[] args){

        Account account = new Account();

        Thread t1 = new WThread(account);
        Thread t2 = new WThread(account);
        Thread t3 = new WThread(account);
        Thread t4 = new DThread(account);
        Thread t5 = new DThread(account);
        
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        
        

    }
}
