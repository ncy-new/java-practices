package Day13Homework.Phone.Bokuto;

public class Bokuto {
    private String name;
    private double height;
    private double weight;

    public void playVolleyboll(){
        System.out.println("打排球的猛禽类，散发木兔光线！！！");
    }
    
    public void eatMeat(){
    System.out.println("来吃烤肉，他说，烤肉哦一西!akashii你也来尝一尝!:D");
    }

    public void show(){
        System.out.println("他是……" + name + "!,身高" + height + "厘米，体重" + weight + "斤");
        playVolleyboll();
        eatMeat();
    }
    public Bokuto(){}
    public Bokuto(String name,double height,double weight){
        playVolleyboll();
        eatMeat();
    }

    public void setName(String name){
        this.name = name ;
    }
    public String getName(){
        return name;
    }

    public void setHeight(double height){
        this.height = height ;
    }
    public double getHeight(){
        return height;
    }

    public void setWeight(double weight){
        this.weight = weight ;
    }
    public double getWeight(){
        return weight;
    }
}
