public class GCD {
    public static int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public static int lcm(int a,int b){
        return (a*b)/gcd(a,b);
    }
    public static void main(String[] args){
        int a=12;
        int b=15;
        System.out.println("GCD of "+a+" and "+b+" is: "+gcd(a,b));
        System.out.println("LCM of "+a+" and "+b+" is: "+lcm(a,b));
    }
}
