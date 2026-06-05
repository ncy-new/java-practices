package Day25.practiceLib;

public class Employee implements Comparable<Employee>{
    private String name ;
    private int id ;
    private int age ;

    public Employee(){}
    public Employee(String name ,int id ,int age){
        this.name = name ;
        this.id = id ;
        this.age = age ;
    }

    
    public void setName(String name){
        this.name = name ;
    }

    public String getName(){
        return name ;
    }


    public void setId(int id){
        this.id = id ;
    }

    public int getId(){
        return id ;
    }


    public void setAge(int age){
        this.age = age ;
    }

    public int getAge(){
        return age ;
    }


    @Override
    public int compareTo(Employee other){
        return this.id - other.id ;
    }
}
