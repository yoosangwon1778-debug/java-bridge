public class Varlables {
    public static void main(String[] args) {
        String name="아메리카노";
        name="카푸치노";
        char size='S';
        size='L';
        int price=4500;
        double rating=4.7;
        long totalSales= 3_000_000_000L;
        boolean iced=true;
        var shop="루나카페";
        System.out.println(name+" size:"+size+", ice? "+ iced);
        System.out.println("가격: "+price+"원");
        System.out.println("평점: "+rating+"점");
        System.out.println("누적매출: "+totalSales+"원");

        System.out.println(7 / 2);
        System.out.println(7 / 2.0);

//        int halfPrice = price / 2;
//        System.out.println("반값: " + halfPrice + "원");
//        final int TAX = 10;
//        System.out.println("세금: " + price * TAX / 100 + "원");
        double d = price;
        int back=(int)4.99;
        System.out.println(d+" "+back);

        int fromText=Integer.parseInt("3000");
        System.out.println(fromText);
        String toText=String.valueOf(price);
        System.out.println(toText+1000);
    }
}
