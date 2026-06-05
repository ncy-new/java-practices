package Day17.Improve;
import java.util.ArrayList;
public class StudentTest {
    public static void main(String[] args) {

        //创建数组存储学生信息
        //Students[] stuArr = new Students[3];

        ArrayList<Students> studentsList = new ArrayList<>();


        //检测重复

        //stuArr[0] = new Students(1,"张三", 20) ;
        studentsList.add( new Students(1,"张三", 20) );

        if(false == examine(studentsList, 2)){
            studentsList.add(new Students(2,"李四", 21));

            //可以直接在代码块里创建新的对象

        }else{
            System.out.println("有学号重复，需要重新定义");
        }
        
        if(false == examine(studentsList, 3)){
            studentsList.add( new Students(3,"王五", 22) );
        }else{
            System.out.println("有学号重复，需要重新定义");
        }


        //遍历打印

        for(int i = 0 ; i < studentsList.size() ; i++){
        //数组要防止空指针异常 调用对象不能为null，会报错
        //同样，ArrayList不需要检查null
            //if(stuArr[i] != null){
                System.out.println("学号" + studentsList.get(i).getNum() + 
                    " 姓名" + studentsList.get(i).getName() + " 年龄" + studentsList.get(i).getAge());
            //}  
        }


        //根据id删除对象
        int index = getIndex(studentsList, 1);

        if(index != -1){
            studentsList.remove(index) ;
        }


        //再次打印没有被删除的学生信息

        for(int i = 0 ; i < studentsList.size() ; i++){
        //数组要防止空指针异常 调用对象不能为null，会报错
            //if(stuArr[i] != null){
                System.out.println("学号" + studentsList.get(i).getNum() + 
                    " 姓名" + studentsList.get(i).getName() + " 年龄" + studentsList.get(i).getAge());
            //}  
        }

        //根据学号给年龄加一
        int index2 = getIndex(studentsList, 2);

        if(index2 != -1){
            int age = studentsList.get(index2).getAge();
            studentsList.get(index2).setAge(age + 1);

        }

        //调用数组冒泡来整理数组
        bubbleSort(studentsList);

        //再次遍历打印
        for(int i = 0 ; i < studentsList.size() ; i++){
        //数组要防止空指针异常 调用对象不能为null，会报错
            //if(stuArr[i] != null){
                System.out.println("学号" + studentsList.get(i).getNum() + 
                    " 姓名" + studentsList.get(i).getName() + " 年龄" + studentsList.get(i).getAge());
            //}  
        }



    }

    public static boolean examine(ArrayList<Students> studentsList , int num){
        //需要在main方法调用，不需要对象，所以要加static
        //括号内解释：1. 需要知道在哪查（学生数组），2. 需要知道查什么（数字）
        
        for(int i = 0 ; i < studentsList.size() ; i++){
            //if(studentsList.get(i) != null){

                //ArrayList不需要null检查，删除会自动把空位补齐

                if(num == studentsList.get(i).getNum()){

                    return true ;
                }

                //这个方法是学生对象的，所以需要用学生对象调用这个方法
                
            //}
        }
        return false ;
    }

    public static int getIndex(ArrayList<Students> studentsList , int num){
        for(int i = 0 ; i < studentsList.size() ; i++){

            //if(stuArr[i] != null){
                if(num == studentsList.get(i).getNum()){
                return i ;
            }
            //}

            
        }
        System.out.println("没有这个id的学生,请重新输入删除");
        return -1 ;

    }

    public static void bubbleSort(ArrayList<Students> studentsList){

         //使用数组冒泡，使学生的ArrayList 根据学号顺序排序

        for(int i = 0 ; i < studentsList.size()-1; i++){
            //-1因为最后一次不需要比较，其他的都已经到达了自己的位置

            for(int j = 0 ; j < studentsList.size()-i-1 ; j++){
                //-i因为后面的已经排序好了
                //-1 防止数组越界，因为循环内需要一个j+1

                //对比两个相邻数的大小，取最大值放在最后面

                if(studentsList.get(j).getNum() > studentsList.get(j+1).getNum()){
                    //Students temp = new Students();
                    //不需要创建多余的对象

                    Students temp = studentsList.get(j);
                    studentsList.set(j, studentsList.get(j+1));
                    studentsList.set(j+1, temp);

                //设置一个临时变量 使两个对象的顺序交换

                }

            }
        }

    }
    
}

