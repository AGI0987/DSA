public class SecLargest {
    public static void main(String[] args){
        int arr[]={1,2,3,4,5,6,4,8,9,10};
        int max=Integer.MIN_VALUE;
        int secmax=Integer.MIN_VALUE;
        for(int i:arr){
            if(i>max){
                secmax=max;
                max=i;
            }
        }
        System.out.println(secmax);
    }
}
