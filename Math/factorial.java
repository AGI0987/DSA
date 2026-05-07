
public class factorial {
    public static void fact(int num){
        int res=1;
        for(int i=1;i<=num;i++){
            res=res*i; 
        }
        System.out.println("Factorial of " + num + " is: " + res);
    }
    public static void main(String[] args){
        int num=5;
        fact(num);
    }
}
