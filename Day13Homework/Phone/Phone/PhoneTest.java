package Day13Homework.Phone.Phone;

public class PhoneTest {
    public static void main(String []args){
        Phone i = new Phone();
        i.setBrand("小米手机");
        i.setPrice(3998);
        i.setColor("黑色");

        i.call();
        i.sendMessage();
        
    }
}
