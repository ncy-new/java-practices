package Day30;

public class Test{
public static void main(String[] args){

	try{
	
	Thread t1 = new Thread(new Run());
	t1.start();

	System.out.println("main start");
	t1.join();

    System.out.println("main end");
    //不知道end放在哪里

	}catch(InterruptedException e){
	    e.printStackTrace();
	
	}finally{
	
	}
	
	}
}
