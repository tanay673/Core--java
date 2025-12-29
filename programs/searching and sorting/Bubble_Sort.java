import java.util.Arrays;

public class Bubble_Sort {

    static void bs(int []arr){
        int len = arr.length;

        for (int i = 0; i < arr.length-1; i++) {
            for (int j = 0; j < arr.length-1-i; j++) {
                if (arr[j]>arr[j+1]) {
                    int temp  = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1]= temp ;
                }
            }
        }
    }
    
    public static void main(String[] args) {
        int arr[] = {2,4,1,3,9,7,8};
        Bubble_Sort.bs(arr);
        System.out.println(Arrays.toString(arr));
    }
}
