import java.util.*;
class Maxmin{
    public static int max(int arr[]){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
    public static int min(int arr[]){
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return min;
    }
    public static void main(String[] args){
        int arr[]={1,2,3,4,5,6,79,7,43};
        int arr2[]=new int[2];
        arr2[0]=min(arr);
        arr2[1]=max(arr);
        System.out.println(Arrays.toString(arr2));
    }
}