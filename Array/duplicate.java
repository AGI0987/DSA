import java.util.HashSet;

public class duplicate {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,2,3};
        HashSet<Integer> set=new HashSet<>();
        System.out.println("Duplicate elements are:");
        for(int i:arr){
            if(set.contains(i)){
                System.out.print(i+" ");
            }else{
                set.add(i);
            }
        }
    }
}
