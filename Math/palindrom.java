public class palindrom {
    public static void palindrom(int num){
        int rev=0;
        int temp=num;
        while(temp!=0){
            int rem=temp%10;
            rev=rev*10+rem;
            temp/=10;
        }
        if(num==rev){
            System.out.println(num+ " is a Palindrom");
        }else{
            System.out.println(num+ " is not a Palindrom");
        }
    }
    public static void main(String[] args) {
        int num=12321;
        palindrom(num);
    }
}
