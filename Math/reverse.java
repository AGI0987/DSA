
public class reverse {
    public static void reve(int num){
        int rev=0;
        while(num!=0){
            int rem=num%10;
            rev=rev*10+rem;
            num/=10;
        }
        System.out.println("Reverse of the number is: "+rev);
    }
    public static void main(String[] args) {
        int num=12345;
        reve(num);
    }
}
