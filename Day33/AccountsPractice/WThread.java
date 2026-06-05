package Day33.AccountsPractice;

public class WThread extends Thread{

    private Account account;

    public WThread(Account account){
        this.account = account;
    }

    @Override
    public void run(){
        account.withdraw(100);
    }

}
