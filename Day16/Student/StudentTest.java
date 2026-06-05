package Day16.Student;

public class StudentTest {
    public static void main(String[] args) {

        //创建数组存储学生信息
        Students[] stuArr = new Students[3];


        //检测重复

        examine(stuArr, 1);
        stuArr[0] = new Students(1,"张三", 20) ;

        if(false == examine(stuArr, 2)){
            stuArr[1] = new Students(2,"李四", 21) ;

            //可以直接在代码块里创建新的对象

        }else{
            System.out.println("有学号重复，需要重新定义");
        }
        
        if(false == examine(stuArr, 3)){
            stuArr[2] = new Students(3,"王五", 22) ;
        }else{
            System.out.println("有学号重复，需要重新定义");
        }


        //遍历打印

        for(int i = 0 ; i < stuArr.length ; i++){
        //数组要防止空指针异常 调用对象不能为null，会报错
            if(stuArr[i] != null){
                System.out.println("学号" + stuArr[i].getNum() + 
                    " 姓名" + stuArr[i].getName() + " 年龄" +stuArr[i].getAge());
            }  
        }


        //根据id删除对象
        int index = getIndex(stuArr, 1);

        if(index != -1){
            stuArr[index] = null ;
        }


        //再次打印没有被删除的学生信息

        for(int i = 0 ; i < stuArr.length ; i++){
        //数组要防止空指针异常 调用对象不能为null，会报错
            if(stuArr[i] != null){
                System.out.println("学号" + stuArr[i].getNum() + 
                    " 姓名" + stuArr[i].getName() + " 年龄" +stuArr[i].getAge());
            }  
        }

        //根据学号给年龄加一
        int index2 = getIndex(stuArr, 2);

        if(index2 != -1){
            int age = stuArr[index2].getAge();
            stuArr[index2].setAge(age + 1);

        }


    }

    public static boolean examine(Students[] stuArr , int num){
        //需要在main方法调用，不需要对象，所以要加static
        //括号内解释：1. 需要知道在哪查（学生数组），2. 需要知道查什么（数字）
        
        for(int i = 0 ; i < stuArr.length ; i++){
            if(stuArr[i] != null){

                if(num == stuArr[i].getNum()){

                    return true ;
                }

                //这个方法是学生对象的，所以需要用学生对象调用这个方法
                
            }
        }
        return false ;
    }

    public static int getIndex(Students[] stuArr , int num){
        for(int i = 0 ; i < stuArr.length ; i++){

            if(stuArr[i] != null){
                if(num == stuArr[i].getNum()){
                return i ;
            }
            }

            
        }
        System.out.println("没有这个id的学生,请重新输入删除");
        return -1 ;

    }

    

    

    /*定义数组存储3个学生对象。

​学生的属性：学号，姓名，年龄。

​ 要求1：添加的时候需要进行学号的唯一性判断。

​ 要求2：添加完毕之后，遍历所有学生信息。

​ 要求3：通过id删除学生信息

​ 如果存在，则删除，如果不存在，则提示删除失败。

​ 要求4：删除完毕之后，遍历所有学生信息。

​ 要求5：id为2的学生，年龄+1岁*/
}

