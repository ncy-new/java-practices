package Day13Homework.Phone.Phone;

public class Phone {
    private String brand;
    private int price;
    private String color;

    public void call(){
        System.out.println("正在使用价格为" + price + color + "的" + brand + "手机打电话……");
    }
    public void sendMessage(){
        System.out.println("正在使用价格为" + price + color + "的" + brand + "手机发短信……");
    }

    public Phone(){}
    public Phone(String brand,int price,String color){
        this.brand = brand;
        this.price = price;
        this.color = color;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }
    public String setBrand(){
        return brand;
    }

    public void setPrice(int price){
        this.price = price;
    }
    public int setPrice(){
        return price;
    }

    public void setColor(String color){
        this.color = color;
    }
    public String setColor(){
        return color;
    }
}
