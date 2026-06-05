package Day18.Students;

public class Student {

    private String name ;
    private int age ;

    public Student(){}
    public Student(String name ,int age ){
        this.name = name ;
        this.age = age;
    }


    public void setName(String name){
        this.name = name ;
    }

    public String getName(){
        return name ;
    }


    public void setAge(int age){
        this.age = age;
    }

    public int getAge(){
        return age ;
    }

    public void print(String name ,int age){
        System.out.println("姓名" + name + " 年龄" + age);
    }
}
