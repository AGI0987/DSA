public class SumOfN {
    public static int sumOfN(int n){
        int sum =n*(n+1)/2;
        return sum;
    }
    public static void main(String[] args) {
        int result=sumOfN(10);
        System.out.println("Sum of first 10 natural numbers is: "+result);
    }
}
