package Day17.Study;
import java.util.Scanner;
public class LogIn {
    public static void main(String[] args){
        //设置密码
        Log agent = new Log();
        Scanner sc = new Scanner(System.in);
        agent.setUserName("宁宁");
        agent.setPassword("123456");

        //用户输入密码 要在循环内
        for(int i = 0 ; i < 3 ; i++){
            System.out.println("请输入用户名");
            String name = sc.next();

            System.out.println("请输入密码");
            String passwordTry = sc.next();
            
            if(agent.analyze(name,passwordTry)){
                System.out.println("登录成功");
                break;
            }else{
                if(i == 3){
                    System.out.println("用户名或密码错误 请找客服喵");
                }else{
                    System.out.println("用户名或密码错误 请重新输入");
                }
            }
        }
        sc.close();

    }

    //判断密码

    
    
}
