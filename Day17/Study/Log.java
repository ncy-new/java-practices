package Day17.Study;

public class Log {
    private String userName;
    private String password;

    public Log(){}
    public Log(String password, String userName){
        this.password = password ;
        this.userName = userName ;

    }


    public void setPassword(String password){
        this.password = password ;
    }

    public String getPassword(){
        return password ;
    }

    public void setUserName(String userName){
        this.userName = userName ;
    }

    public String getUserName(){
        return userName ;
    }

    // 核心的判断逻辑方法
    // 只需要接收用户尝试输入的用户名和密码
    public boolean analyze(String name, String passwordTry) {
        // 比较用户输入和存储的正确值
        return name.equals(this.userName) && passwordTry.equals(this.password);
        //做对比直接使用对象，让对象调用
    }
}

