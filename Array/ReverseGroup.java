public class ReverseGroup {
    public static void reverseGroup(int arr[], int k){
        int n=arr.length;
        for(int i=0;i<n;i+=k){
            int start=i;;
            int end=Math.min(i+k-1,n-1);
            while(start<end){
                int temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                start++;
                end--;
            }
        }
    }
    public static void main(String[] args){
        int arr[]={2,3,4,5,6,7,8,9};
        int k=4;
        reverseGroup(arr,k);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}
