/*                          Maximum consecutive one’s (or zeros) in a binary array

Given a binary array arr[] consisting of only 0s and 1s, find the length of the longest contiguous sequence of either 1s or 0s in the array.

*/

public class MaxConsecutiveOne {
    public static int maxOne(int arr[]){
        if(arr.length==0){
            return 0;
        }
        int maxcount=0;
        int count=1;
        for(int i=1;i<arr.length;i++){
            if(arr[i]==arr[i-1]){
                count++;
            }else{
                maxcount=Math.max(maxcount,count);
                count=1;
            }
        }
        return Math.max(maxcount,count);
    }
    public static void main(String[] args){
        int arr[]={1,0,1,0,1,1,1,0,0,0,0,1};
        System.out.println(maxOne(arr));
    }
}
