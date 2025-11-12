//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    System.out.println(isSorted(new int[]{2, 4, 5, 6, 8, 9},6));
    }

    static boolean isSorted(int arr[], int n) {
        // Code Here
        for(int i=0;i<n-1;i++){
            if(arr[i]>arr[i+1]){
                return false;

            }
        }
        return true;
    }
}

