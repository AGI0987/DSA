import java.util.*;
public class moveZero {
    public static int[] move(int arr[]){
        int count=0;
        for(int i:arr){
            if(i!=0){
                arr[count++]=i;
            }
        }
        while(count<arr.length){
            arr[count++]=0;
        }
        return arr;
    }
    public static void main(String[] args){
        int arr[]={0,5,6,7,0,5,6,0,8,9,0,2,3};
        System.out.print(Arrays.toString(move(arr)));
    }
}
