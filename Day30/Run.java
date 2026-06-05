package Day30;

public class Run implements Runnable{

    @Override
    public void run(){

        try{

            System.out.println("A");
	        Thread.sleep(1000);
	        System.out.println("B");

        }catch(InterruptedException e){

            e.printStackTrace();

        }finally{
            
        }

	
	}
}
