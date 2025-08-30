package Recursion.Assignments;
import java.util.ArrayList;
import java.util.List;
public class Sequence {
    public static void main(String[] args) {
       int[] a = {10, 15};
       int[] b = {1, 5, 20,25};
      for (int num : a) {
         List<Integer> seq = new ArrayList<>();
         seq.add(num);
         fromB(a, b, num, seq);  // next pick comes from b
       }
    }
    // Now from b
    static void fromB(int[] a, int[] b, int prev, List<Integer> seq) {
        for (int num : b) {
            if (num > prev) {
                List<Integer> newSeq = new ArrayList<>(seq);
                newSeq.add(num);
                System.out.println(newSeq); // Only print when ending at b
                fromA(a, b, num, newSeq);
            }
        }
    }
    // Now from a
    static void fromA(int[] a, int[] b, int prev, List<Integer> seq) {
        for (int num : a) {
            if (num > prev) {
                List<Integer> newSeq = new ArrayList<>(seq);
                newSeq.add(num);
                fromB(a, b, num, newSeq);
            }
        }
    }
}   
