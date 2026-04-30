public class thirdLargest {
    public static void main(String[] args){
        int arr[]={1,2,3,4,5,6,7,8};
        int max=Integer.MIN_VALUE;
        int secmax=Integer.MIN_VALUE;
        int thirdmax=Integer.MIN_VALUE;
        for(int i:arr){
            if(i>max){
                thirdmax=secmax;
                secmax=max;
                max=i;
            }else if(i>secmax && i!=max){
                thirdmax=secmax;
                secmax=i;
            }
        }
        System.out.println(thirdmax);
    }
}
