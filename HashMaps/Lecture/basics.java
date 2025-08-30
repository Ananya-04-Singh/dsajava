package HashMaps.Lecture;

import java.util.HashSet;

public class basics {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();

        hs.add(3);
        hs.add(100);
        hs.add(90);
        hs.add(200);
        System.out.println(hs);
        for(int ele : hs){
            System.out.print(ele + " ");
        }
        System.out.println("size of the hashset is..."+hs.size());
        hs.remove(90);
        System.out.println(hs);
        System.out.println("size of the hashset is..."+hs.size());
        System.out.println(hs.contains(90));
        Object [] arr = hs.toArray();
        for(int i=0 ;i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }



    }
}
