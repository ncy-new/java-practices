package Day13Homework.Pet;

public class Cat {
    private String color ;
    private String breed ;

    public void eat(){
        System.out.println(color + "的" + breed + "正在吃鱼");
    }
    public void catchMouse(){
        System.out.println(color + "的" + breed + "正在逮老鼠");
    }

    public Cat(){}
    public Cat(String color,String breed){
        this.color = color ;
        this.breed = breed ;
    }

    public void setColor(String color){
        this.color = color ;
    }
    public String getColor(){
        return color ;
    }

    public void setBreed(String breed){
        this.breed = breed ;
    }
    public String getBreed(){
        return breed ;
    }
}
