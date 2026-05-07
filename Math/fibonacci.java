
public class fibonacci {
    public static void fib(int n){
        int a=0;
        int b=1;
        for(int i=1;i<=n;i++){
            int c=a+b;
            System.out.print(a+" ");
            a=b;
            b=c;
        }
    }
    public static void main(String[] args){
        int n=10;
        fib(n);
    }
}
