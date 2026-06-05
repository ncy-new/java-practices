package Day34.Threads;

public class Ticket {
    private int ticket = 100;

    public Ticket(){}

    public synchronized void sell(){

        if(ticket > 0){
            System.out.println(Thread.currentThread().getName() + "卖出第" + ticket + "张票，剩余" + (ticket - 1));
        }
        ticket--;

    }
}
