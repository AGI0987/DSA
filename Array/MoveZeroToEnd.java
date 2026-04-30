public class MoveZeroToEnd {
    public static void moveZero(int arr[]){
        int n=arr.length;
        int count=0;
        for(int i:arr){
            if(i!=0){
                arr[count++]=i;
            }
        }
        while(count<n){
            arr[count++]=0;
        }
    }
    public static void main(String[] args){
        int arr[]={0,4,5,0,0,0,6,7,0,1,8};
        moveZero(arr);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}
