package Day13.Girlfriend.User;
//创建对象
public class User {
    private String username;
    private String password;
    private String email;
    private String gender;
    private int age ;

    //空参构造
    public User(){}
    //带全部参数的构造 作用：接收使用的方法的值（下面），给上面的private赋值
    public User(String username,String password,String email,String gender,int age){
        this.username = username;
        this.password = password;
        this.email = email;
        this.gender = gender;
        this.age = age;
    }
    //为了访问private的数据，需要使用set和get方法
    public void setName(String username){
        this.username = username ;
    }
    public String getName(){
        return username ;
    }
    
    public void setPassword(String password){
        this.password = password ;
    }
    public String getPassword(){
        return password ;
    }

    public void setEmail(String email){
        this.email = email ;
    }
    public String getEmail(){
        return email ;
    }

    public void setGender(String gender){
        this.gender = gender ;
    }
    public String getGender(){
        return gender ;
    }

    public void setAge(int age){
        this.age = age ;
    }
    public int getAge(){
        return age ;
    }
    //为什么不需要获取，因为age本身就在这个对象里面（上面的setage已经赋值了）
    //方法可以直接访问成员变量

}
