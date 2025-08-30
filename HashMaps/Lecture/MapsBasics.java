package HashMaps.Lecture;

import java.util.HashMap;

public class MapsBasics {
    public static void main(String[] args) {
        HashMap<String , Integer> map = new HashMap<>();

        map.put("Ayushi" , 3);
        map.put("Tanya",200);
        map.put("Ananya",90);
        map.put("Tripti",200);
        System.out.println(map+" " + map.size());
        System.out.println(map.containsValue(3));
        System.out.println(map.containsKey("Ananya"));
        map.remove("Ayushi");
        System.out.println(map.get("Tanya"));
        for(String key : map.keySet()){
            System.out.println(key + " " + map.get(key));
        }
         for(int val : map.values()){
            System.out.println(val + " ");
        }
         for(Object pair : map.entrySet()){
            System.out.println(pair);
        }
    }
}
