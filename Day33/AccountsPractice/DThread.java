package Day33.AccountsPractice;

public class DThread extends Thread{
    
    private Account account;

    public DThread(Account account){
        this.account = account;
    }

    @Override
    public void run(){
        account.deposit(100);
    }
}
