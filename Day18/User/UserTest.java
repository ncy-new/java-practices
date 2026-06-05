package Day18.User;
import java.util.ArrayList;
import java.util.Scanner;
public class UserTest {
    public static void main(String[] args) {
        //1. 存入3个用户对象
        ArrayList<User> userList = new ArrayList<>();
        
        User u1 = new User("1", "张三", "123456");
        User u2 = new User("2", "李四", "123456");
        User u3 = new User("3", "王五", "123456");

        userList.add(u1);
        userList.add(u2);
        userList.add(u3);

        //输入id然后查找

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要查找的id");
        String systemInId = sc.next();
        boolean result = judge(userList,systemInId);

        System.out.println(result);
        
        sc.close();
    }

    //2. 定义一个方法，根据id查找对应的用户信息
    public static boolean judge(ArrayList<User> userList, String systemInId){
        //同一类的静态方法只能调用静态方法
    
        for(int i = 0 ; i < userList.size() ; i++){
            if(systemInId.equals(userList.get(i).getId())){
            //if(systemInId.equals(userList.get(i)) 这样只是对对象和字符串进行比较，无法得出结论
            
                return true ;
            }
        }
        return false;
        //首先get id
        //其次循环，看是否有相同的，如果有，return true
    }
}
