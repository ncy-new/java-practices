package Day22;

import java.util.ArrayList;

public class Homework1 {
    public static void main(String[] args) {
        ArrayList<String> strList = new ArrayList<>();

        strList.add("aaa");
        strList.add("bbb");
        strList.add("aaa");
        strList.add("aaa");
        strList.add("ccc");
        strList.add("bbb");

        for(int i = 0 ; i < strList.size() ; i ++){
            System.out.println(strList.get(i));
        }

    }
    
}
