import java.util.Arrays;

public class MoveAllZeroToEnd {
    public static void main(String[] args) {
        int arr []={1,32,5,7,0,0,34,0,3,0,3,0};

        for(int i=0;i<arr.length;i++){
            for(int j=1;j<arr.length-2;j++){
                if(arr[j]==0&&arr[j+1]!=0){
                   arr[j]=arr[j+1];
                    arr[j+1]=0;

                }
            }
        }
//        System.out.println(Arrays.toString(arr));

        int i=0,j=arr.length-1;
        while(i<j){
                System.out.println("while "+arr[i]+","+i+ "  "+j);
            if(arr[i]==0){
                while(arr[j]==0&&i<j){
                        j--;
                }
                arr[i]=arr[j];
                arr[j]=0;
                j--;

                i++;
            }else{
                i++;
            }
        }
        System.out.println(Arrays.toString(arr));

    }
}
