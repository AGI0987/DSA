public class RotateArray {
    public static void rotate(int[] arr, int k){
        int n=arr.length;
        for(int i=0;i<k;i++){
            int first=arr[0];
            for(int j=0;j<n-1;j++){
                arr[j]=arr[j+1];
            }
            arr[n-1]=first;
        }
    }
    public static void main(String[] args){
        int arr[]={2,3,4,5,6,7,8};
        int k=3;
        rotate(arr,k);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}
