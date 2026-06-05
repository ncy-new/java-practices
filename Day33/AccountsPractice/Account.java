package Day33.AccountsPractice;

public class Account {

    private int balance;

    public Account(){
        this.balance = 1000;
    }

    public Account(int balance){
        this.balance = balance;
    }

    public int getBalance(){
        return balance;
    }

    public synchronized void withdraw(int money){
         balance -= money;
         System.out.println("取钱100元 余额：" + getBalance());
    }

    public synchronized void deposit(int money){
        balance += money ;
        System.out.println("存钱100元 账户余额：" + getBalance());
    }
    
}
