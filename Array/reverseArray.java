public class reverseArray {
    public static void reverse(int arr[]){
        int start=0;
        int end = arr.length;
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end-1];
            arr[end-1]=temp;
            start++;
            end--;
        }
    }
    public static void main(String[] args){
        int arr[]={1,2,3,4,5,6};
        reverse(arr);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}
