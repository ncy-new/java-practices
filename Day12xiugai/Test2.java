package Day12xiugai;

public class Test2 {
    public static void main(String []args){
        int count = 0;
        
        for(int i = 101 ; i <= 200 ; i++){
            boolean result = true;
            for(int j = 2 ; j < i ; j++){
            if(i % j == 0){
                result = false;
                break;
            }
        }
            
            if(result){
                System.out.println("素数为" + i);
                count++;
            }
        }
        System.out.println("素数的个数为" + count);
    }
    
}
