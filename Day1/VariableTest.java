package Day1;
public class VariableTest {
    //主入口
    public static void main(String[] args){
        //一开始没有乘客
        int count = 0;
        //上一位
        count = count + 1;
        //上两位，下一位
        count = count + 2 - 1;
        //上两位，下一位
        count = count + 2 - 1;
        //下一位
        count = count - 1;
        //上一位
        count = count + 1;
        System.out.println(count);
    }
}
