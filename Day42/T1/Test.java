package Day42.T1;

public class Test {
    public static void main(String[] args){
        MyThread t1 = new MyThread();
        Runnable r = new MyRunnable();
        Thread t2 = new Thread(r);

        t1.start();
        t2.start();

        System.out.println("main线程执行");

        }


}
