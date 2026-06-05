package Day14.String;
import java.util.Scanner;
public class Password {
    public static void main(String[] args) {
        
        String rightUserName = "Martina" ;
        String rightPassword = "123456" ;

        Scanner sc = new Scanner(System.in);
        
        for(int i = 0 ; i < 3 ; i++){

            System.out.println("请输入用户名");
            String userName = sc.next();
            System.out.println("请输入密码");
            String password = sc.next();

            if (rightUserName.equals(userName) && rightPassword.equals(password)){
                System.out.println("登录成功");
                break;
            }else{
                if(i ==2){
                    System.out.println("用户名或密码错误,无尝试次数");
                }else{
                    System.out.println("用户名或密码错误,您还有" + (2-i) + "次机会");
                }
            }
        }
        sc.close();
    }
    
}
