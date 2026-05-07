
public class countdigit {
    public static void count(int num){
        int count=0;
        while(num!=0){
            num/=10;
            count++;
        }
        System.out.print("Number of count of digit:"+count);
    }
    public static void main(String[] args) {
        int num=12345;
        count(num);
    }
}
