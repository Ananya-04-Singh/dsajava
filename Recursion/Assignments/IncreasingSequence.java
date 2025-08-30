package Recursion.Assignments;
import java.util.ArrayList;
import java.util.List;
public class IncreasingSequence {
    public static void main(String[] args) {
        int n = 4; // Numbers from 1 to 4
        int k = 2;  // Sequence length
        List<List<Integer>> sequences = generateSequences(n, k);       
        // Print all sequences
        for (List<Integer> seq : sequences) {
            System.out.println(seq);
        }
    }
    public static List<List<Integer>> generateSequences(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        buildSequences(1, n, k, new ArrayList<>(), result);
        return result;
    }

    private static void buildSequences(int start, int n, int k, 
                                     List<Integer> current, 
                                     List<List<Integer>> result) {
        // Base case: sequence is complete
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Recursive case: try each possible next number
        for (int num = start; num <= n; num++) {
            List<Integer> newSequence = new ArrayList<>(current); // Create new list
            newSequence.add(num); // Add current number
            buildSequences(num + 1, n, k, newSequence, result); // Recurse
        }
    }
}