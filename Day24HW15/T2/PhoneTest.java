package Day24HW15.T2;

public class PhoneTest {

    public static void main(String[] args) {

        Phone oldPhone = new OldPhone();
        usePhone(oldPhone);

        Phone newPhone = new NewPhone();
        usePhone(newPhone);
        
    }

    //不能用main方法

    public static void usePhone(Phone p){
        

        p.call();
        p.sendMessage();

        if(p instanceof NewPhone){
            
            NewPhone np = (NewPhone) p ;
            np.playGame();
            
        } else {
            System.out.println("这不是一个新手机，无法玩游戏");
        }

        System.out.println("---");


    }
}
