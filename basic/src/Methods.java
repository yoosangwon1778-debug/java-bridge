public class Methods {

    static int addTax(int price) {
        return price + price * 10 / 100;
    }

    static void printMenu(String name, int price) {
        System.out.println(name+" : "+price+"원");
    }

    static int total(int price) {
        return price;
    }

    static int total(int price,int count) {
        return price*count;
    }


    public static void main(String[] args) {
        printMenu("아메리카노",4500);
        System.out.println("세금포함 "+addTax(4500));
        System.out.println("총금액 "+total(4500));
        System.out.println("총금액 "+total(4500, 3));
    }
}
