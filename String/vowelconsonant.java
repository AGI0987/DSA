public class vowelconsonant {
    public static int vowel(String str){
        int count=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a' || ch=='e' ||ch=='i' || ch=='o' || ch=='u'){
                count++;
            }
        }
        return count;
    }
    public static int consonant(String str){
        int count=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch!='a' && ch!='e' &&ch!='i' && ch!='o' && ch!='u'){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String str = "hello world";
        int vowelCount = vowel(str);
        int consonantCount = consonant(str);
        System.out.println("Number of vowels: " + vowelCount);
        System.out.println("Number of consonants: " + consonantCount);
    }
}
