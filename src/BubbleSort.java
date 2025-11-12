import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int arr[]= {1,2,4,6,32,6,2,9};

        for(int j=0;j<arr.length-1;j++){
            int swaps=0;
            for(int i=0;i<=arr.length-2-j;i++){
                if(arr[i]>arr[i+1]){
                   // System.out.print(arr[j]+" ");
                    int temp=arr[i+1];
                    arr[i+1]=arr[i];
                    arr[i]=temp;
                    swaps++;
                }
            }
            if(swaps==0){
                break;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
