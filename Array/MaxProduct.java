/*              Maximum product of a triplet (subsequence of size 3) in array
        Given an integer array, find a maximum product of a triplet in the array.
*/

import java.util.Arrays;

public class MaxProduct {
    public static int maxProduct(int arr[]){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length-2;i++){
            for(int j=i+1;j<arr.length-1;j++){
                for(int k=j+1;k<arr.length;k++){
                    int prd=arr[i]*arr[j]*arr[k];
                    if(prd>max){
                        max=prd;
                    }
                }
            }
        }
        return max;
    }
    public static void main(String[] args){
        int arr[]={2,3,4,5,6,7,8};
        System.out.println(maxProduct(arr));
    }
}
