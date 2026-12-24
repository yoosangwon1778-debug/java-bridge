public class Methods2 {

    static void hello(){
        System.out.println("안녕하세요");
    }

    static void welcome(String name){
        System.out.println(name+"님, 안녕하세요");
    }

    static int add(int a, int b){
        return a+b;
    }

    static int add(int a, int b, int c){
        return a+b+c;
    }

    public static void main(String[] args) {
        hello();
        welcome("상원");
        System.out.println(add(5,9));
        System.out.println(add(5,9, 10));
    }
}
