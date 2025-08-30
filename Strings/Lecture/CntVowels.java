package Strings.Lecture;
public class CntVowels {
    public static void main(String[] args){
        String s="Welcomei to you in Coding World";
        int cnt=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(isVowel(ch))
            cnt++;
        } 
        System.out.println(s);
        System.out.println(cnt);
    }
    public static boolean isVowel(char ch){
        if(ch=='a'||ch=='A') return true;
        if(ch=='e'||ch=='E') return true;
        if(ch=='i'||ch=='I') return true;
        if(ch=='o'||ch=='O') return true;
        if(ch=='u'||ch=='U') return true;
        return false;
    }
}
