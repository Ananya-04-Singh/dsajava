package Sorting;
public class ArraySorted {
    public static void main(String[] args){
        int []a = {2,6,3,8,5};
        boolean flag = false;
        for(int i=0;i<a.length-1;i++){
            if(a[i+1]>=a[i])    flag = true;
               else             flag =false;
        }
     System.out.println(flag);

    }
}
