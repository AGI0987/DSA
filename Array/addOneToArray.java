import java.util.Arrays;

public class addOneToArray {
    public static void add(int arr[]){
        int carry=1;
        for(int i=arr.length-1;i>=0;i--){
            int sum=arr[i]+carry;
            if(sum==10){
                arr[i]=0;
                carry=1;
            }else{
                arr[i]=sum;
                break;
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3};
        int arr2[]=new int[arr.length];
        add(arr);
        System.arraycopy(arr, 0, arr2, 0, arr.length);
         System.out.print(Arrays.toString(arr2));
    }
}
