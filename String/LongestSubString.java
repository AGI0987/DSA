import java.util.*;
public class LongestSubString{
    public static int Longest(String str){
        HashSet<Character> set=new HashSet<>();
        int maxlength=0;
        int left=0;
        for(int right=0;right<str.length();right++){
            while(set.contains(str.charAt(right))){
                set.remove(str.charAt(left));
                left++;
            }
            set.add(str.charAt(right));
            maxlength=Math.max(maxlength,right-left+1);
        }
        return maxlength;
    }
    public static void main(String[] args) {
        String str = "abcabcbb";
        int res = Longest(str);
        System.out.println("The length of the longest substring without repeating characters is: " + res);
    }
}