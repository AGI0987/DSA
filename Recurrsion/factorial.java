
public class factorial {
    public static int fac(int n){
        if(n==0||n==1){
            return 1;
        } 
        return n*fac(n-1);   
    }
    public static void main(String[] args) {
        int n = 5;
        int res = fac(n);
        System.out.println("The factorial of " + n + " is: " + res);
    }
}
