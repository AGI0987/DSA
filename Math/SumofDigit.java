
public class SumofDigit {
    public static void sum(int num){
        int sum=0;
        while(num!=0){
            int rem=num%10;
            sum+=rem;
            num/=10;
        }
        System.out.println("Sum of the digit is: "+sum);
    }
    public static void main(String[] args) {
        int num=12345;
        sum(num);
    }
}
