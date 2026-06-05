package Day22.Homework4;

public class Book {
    private int num ;
    private String bookName ;
    private String autherName ;
    private int price ;

    public Book(){}
    public Book(int num ,String bookName ,String autherName ,int price){
        this.num = num ;
        this.bookName = bookName ;
        this.autherName = autherName ;
        this.price = price ;
    }


    public void setNum(int num){
        this.num = num ;
    }

    public int getNum(){
        return num ;
    }


    public void setBookName(String bookName){
        this.bookName = bookName ;
    }

    public String getBookName(){
        return bookName ;
    }


    public void setAutherName(String autherName){
        this.autherName = autherName ;
    }

    public String getAutherName(){
        return autherName ;
    }


    public void setPrice(int price){
        this.price = price ;
    }

    public int getPrice(){
        return price ;
    }

}
