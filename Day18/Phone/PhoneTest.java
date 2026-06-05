package Day18.Phone;
import java.util.ArrayList;
public class PhoneTest {
    public static void main(String[] args){

        Phone p1 = new Phone("小米", 1000);
        Phone p2 = new Phone("苹果", 8000);
        Phone p3 = new Phone("锤子", 2999);

        ArrayList<Phone> phoneList = new ArrayList<>();
        

        phoneList.add(p1);
        phoneList.add(p2);
        phoneList.add(p3);


    }

    public static ArrayList<Phone> getAL(ArrayList<Phone> phoneList){
        ArrayList<Phone> newPhoneList = new ArrayList<>();

        for(int i = 0 ; i < phoneList.size() ; i++){

            if(phoneList.get(i).getPrice() < 3000){
                newPhoneList.add(phoneList.get(i));
            }
        }

        /*使用增强for循环
        for(Phone phone : phoneList) {
            if(phone.getPrice() < 3000){
                newPhoneList.add(phone);
            }
        }
        phone代表的是循环正在处理的当前元素，作为临时变量名
        在foreach循环代表ArrayList中的每个对象
        从而调用方法
        在每个循环都指向phoneLIst的下一个对象*/

        return newPhoneList ;
    }
}
