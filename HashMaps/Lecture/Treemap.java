package HashMaps.Lecture;

import java.util.TreeMap;

public class Treemap {
    public static void main(String[] args) {
        TreeMap<String , Integer> map = new TreeMap<>();

        map.put("Shivaay" , 3);
        map.put("Tanya",200);
        map.put("Ananya",90);
        map.put("Tripti",200);
        System.out.println(map+" " + map.size());
    }
}
