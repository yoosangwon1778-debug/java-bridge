public class ControlFlow {
    public static void main(String[] args) {
        int price=4500;

        if(price>=5000){
            System.out.println("비싼 편");
        }else if(price>=3000){
            System.out.println("보통");
        }else{
            System.out.println("저렴");
        }

        String size="L";
        int extra=switch(size){
            case "S"->0;
            case "M"->500;
            case "L"->1000;
            default -> throw new IllegalArgumentException("없는 사이즈"+size);
        };
        System.out.println("사이즈 추가금: "+extra);


        for(int i=1;i<=3;i++){
            System.out.println(i+"번째 손님");
        }
        String[] menus={"아메리카노","라떼","모카"};
        for(String m:menus){
            System.out.println("- "+m);
        }
        String a="라떼";
        String b=new String("라떼");
        System.out.println(a==b);
        System.out.println(a.equals(b));
    }
}

