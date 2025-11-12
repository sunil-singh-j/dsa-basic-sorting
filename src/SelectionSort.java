import java.util.Arrays;

public class SelectionSort {
    //find minimum element and push to the first index
    public static void main(String[] args) {
        int arr[]={2,34,6,87,34,6,89};
        for(int i=0;i<arr.length-1;i++){
            int min=arr[i];
            int index=i;
            for(int j=i+1;j<arr.length-1;j++){
                if(arr[j]<min){
                    min=arr[j];
                    index=j;
                }
            }
            int temp=arr[index];
            arr[index]=arr[i];
            arr[i]=temp;

        }
        System.out.println(Arrays.toString(arr));
    }
}
