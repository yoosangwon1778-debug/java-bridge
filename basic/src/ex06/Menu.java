package ex06;

public class Menu {
    private final String name;
    private int price;

    public Menu(String name, int price) {
        this.name = name;
        this.price = price;
    }
    public String getName(){
        return  name;
    }
    public int getPrice(){
        return price;
    }
    public void setPrice(int price){
        if(price<0){
            System.out.println("가격은 0보다 작을 수 없어요.");
            return;
        }
        this.price=price;
    }

    public String info() {
        return name + " " + price + "원";
    }
}
