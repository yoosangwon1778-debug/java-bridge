import java.util.*;

public class ListMapSet {
    public static void main(String[] args) {
        int[] prices = {4500, 5000, 5500};
//        System.out.println(prices.length);
//        System.out.println(prices[0]);
        List<String> menus = new ArrayList<>();
        menus.add("아메리카노");
        menus.add("라떼");
        menus.add("모카");
        menus.remove("모카");
//        System.out.println(menus+" 개수: "+menus.size()+" 0번:"+menus.get(0));
    Map<String,Integer> priceMap=new HashMap<>();
    priceMap.put("라떼",4500);
    priceMap.put("아메리카노",3300);


//        System.out.println("라떼: "+priceMap.get("라떼"));
//        System.out.println("아메리카노: "+priceMap.get("아메리카노"));
//        System.out.println("모카: "+priceMap.get("모카"));
//        System.out.println("모카: "+priceMap.getOrDefault("모카",0));

        for(Map.Entry<String,Integer>e:priceMap.entrySet()){
//            System.out.println(e.getKey() + " = "+e.getValue());
        }
        Set<String> tags=new HashSet<>();
        tags.add("커피");
        tags.add("커피");
        tags.add("디저트");

        System.out.println("태그 개수: "+tags.size());
    }
}
