package HashMaps.Assignments;
import java.util.*;
public class Winner {
    
    public static void findWinner(String ballots[]) {
     Map<String, Integer> voteCountMap = new HashMap<>();
     for (String ballot : ballots) {
         if (voteCountMap.containsKey(ballot))
           voteCountMap.put(ballot,voteCountMap.get(ballot) + 1);
         else
         voteCountMap.put(ballot, 1);
        }
     int maxVotes = 0;
     String winner = "";
     for (Map.Entry<String, Integer> entry :voteCountMap.entrySet()) {
         String candidate = entry.getKey();
         Integer voteCount = entry.getValue();
         if (voteCount > maxVotes) {
         maxVotes = voteCount;
         winner = candidate;
         } else if (voteCount == maxVotes &&
         winner.compareTo(candidate) > 0)
         winner = candidate;
        }
     System.out.println("The winner is: " + winner);
    }
    public static void main(String[] args) {
     String[] ballots = { "john", "johnny", "jackie","johnny",
                            "john", "jackie", "jamie","jamie",
                            "john", "johnny", "jamie","johnny","john" 
                        };
     findWinner(ballots);
    }
}
