package Day15.Car;

public class Car {
    private String brand ;
    private int price ;
    private String color ;

    public Car(){}

    public Car(String brand, int price, String color){
    }

    public void setBrand(String brand){
        this.brand = brand ;
    }

    public String getBrand(){
        return brand ;
    }


    public void setPrice(int price){
        this.price = price ;
    }

    public int getPrice(){
        return price ;
    }


    public void setColor(String color){
        this.color = color ;
    }

    public String getColor(){
        return color ;
    }


    public void print(String brand ,int price ,String color){
        System.out.println("车的牌子是" + brand + " 价格是" + price + " 颜色为" + color);
    }
}
