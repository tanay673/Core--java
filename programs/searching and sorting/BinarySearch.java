public class BinarySearch {

    static int biSer(int arr[] , int target){
        int left = 0;
        int right = arr.length-1;

        while (left <= right) {
            int mid = left + (right- left)/2 ;//prevents integer overflows for large values 

            if (arr[mid] == target){
                return mid;
            }
            else if(arr[mid] < target){
                left = mid+1;
            }
            else{
                right = mid-1;
            }
            
        }
        return -1 ; // target not found
    }
    
    public static void main(String[] args) {
        int arr[] = {10 ,11,15,55,99,109};
        System.out.println(biSer(arr, 109));
        
    }
}
