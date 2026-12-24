package ex06;

public class Main {
    public static void main(String[] args) {
        Menu americano = new Menu("아메리카노",4500);
        Menu latte = new Menu("라떼",5000);


        System.out.println(americano.info());
        System.out.println(latte.getName()+" / "+latte.getPrice());

        latte.setPrice(-100);
        latte.setPrice(4300);
        System.out.println(latte.info());
    }
}
