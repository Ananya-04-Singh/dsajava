package BinarySearch.Assignments;
import java.util.Scanner;
public class DecreasingBinarySearch {
 public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        int [] arr={99,88,77,66,55,44};
        int i=0,j=arr.length-1;
        int x;
        Boolean flag=false;
        x=sc.nextInt();
        while(i<=j){
          int mid =i+(j-i)/2;
          if( arr[mid]==x){
            flag=true;
              System.out.print("found  ");
              break;
            } else if(arr[mid]>x)     i=mid+1;
             else if(arr[mid]<x)    j=mid-1;
        }
        if(!flag) System.out.print("not found");
        sc.close();
    }
}

