package HashMaps.Assignments;
import java.util.*;
public class conditions {
  static boolean isPossible(int N, int A[], int X, int Y,int Z) {
     HashSet<Integer> S = new HashSet<>();
     int curr = 0;
     for (int i = 0; i < N; i++) {
          curr += A[i];
          S.add(curr);
        }
     for (int it : S) {
         if (!S.contains(it + X) && !S.contains(it + X +Y) && !S.contains(it + X + Y + Z)) {
             return true;
            }
        }
      return false;
    }
   public static void main(String[] args) {
     int N = 10, X = 5, Y = 7, Z = 5;
     int A[] = { 1, 3, 2, 2, 2, 3, 1, 4, 3, 2 };
     boolean answer = isPossible(N, A, X, Y, Z);
     if (answer == true) { 
         System.out.print("YES" + "\n");
        } else {
            System.out.print("NO" + "\n");
        }  
    }
}

