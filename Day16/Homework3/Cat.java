package Day16.Homework3;

public class Cat {

    private String name ;
    private int age;
    private String sex ;
    private String hobby ;

    public Cat(){}
    public Cat(String name, int age ,String sex ,String hobby ){
        this.name = name ;
        this.age = age ;
        this.sex = sex ;
        this.hobby = hobby ;
    }

    public void setName(String name){
        this.name = name ;
    }

    public String getName(){
        return name;
    }


    public void setAge(int age){
        this.age = age ;
    }

    public int getAge(){
        return age;
    }


    public void setSex(String sex){
        this.sex = sex ;
    }

    public String getSex(){
        return sex;
    }


    public void setHobby(String hobby){
        this.hobby = hobby ;
    }

    public String getHobby(){
        return hobby;
    }

    
}
