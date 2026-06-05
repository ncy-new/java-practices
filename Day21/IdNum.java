package Day21;
import java.util.Scanner;
public class IdNum {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入身份证号码");

        String idNum = sc.next();

        boolean result = getJudge(idNum);

        System.out.println(result);

        sc.close();

    }

    public static boolean getJudge(String idNum){
        if(idNum.length() != 18){
            return false ;
        }

        char[] chs = new char[idNum.length()];
            

        for(int i = 0 ; i < idNum.length()-1 ; i++){
            chs[i] = idNum.charAt(i);

            if(chs[i] < '0' || chs[i] > '9'){
                return false;
            }
                
                        
        }
            

        char lastChar = idNum.charAt(17);

        if(lastChar >= '0' && lastChar <= '9'){
            return true ;
        }else if(lastChar == 'X'){
            return true ;
        }else{
            return false ;
        }

        

    }
    
}
