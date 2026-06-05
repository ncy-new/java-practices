package Day24HW15.T3part;

public class HaveFunN {

    public static void main(String[] args) {
        fun.fun();
    }
    
    static Fun fun = new Fun(){
        @Override
        public void fun(){
            System.out.println("im having fun");
        }
    };

}
