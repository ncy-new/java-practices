package Day18;

public class PhoneNum {
    public static void main(String[] args) {
        String phoneNum = "18575625825" ;

        StringBuilder changeNum = new StringBuilder();

        changeNum.append(phoneNum);
        String jiami = " **** " ;
        changeNum.replace(3, 7, jiami);
        //这个

        System.out.println(changeNum.toString());
    }
}