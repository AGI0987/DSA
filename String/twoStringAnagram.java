import java.util.Arrays;
public class twoStringAnagram {
    public static void check(String str1, String str2){
        str1=str1.replaceAll("\\s", "");
        str2=str2.replaceAll("\\s", "");        
        if(str1.length()!=str2.length()){
            System.out.print("Not Anagram");
        }
        else{
            char[] ch1=str1.toCharArray();
            char[] ch2=str2.toCharArray();
            Arrays.sort(ch1);
            Arrays.sort(ch2);     
            if(Arrays.equals(ch1, ch2)){
                System.out.print(str1+" and "+str2+" are Anagrams");
            }
            else{
                System.out.print(str1+" and "+str2+" are not Anagrams");
            }   
        }
    }
    public static void main(String[] args) {
        String str1="listen";
        String str2="silent";
        check(str1, str2);
    }
}
