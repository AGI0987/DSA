public class LinearSearch {
    public static void search(int arr[],int key){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                System.out.println("index of "+key+" is: "+i);
                return;
            }
        }
    }
    public static void main(String[] args){
        int arr[]={3,4,5,6,7,8,2,};
        int key=5;
        search(arr,key);
    }
}
