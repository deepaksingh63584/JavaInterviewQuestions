public class KthLargestNumber {
    public static void main(String[] args) {
        int [] arr = {10, 5 ,20, 8 ,15, 7, 11, 4};
        int k = 3;
        int n = arr.length;
        int largest = 0;
        for(int i = 0; i < k; i++){
            largest = Integer.MIN_VALUE;
            for(int j = 0; j < n; j++){
                if(arr[j] > largest){
                    largest = arr[j];
                }
            }
            for(int j = 0; j < n; j++){
                if(arr[j] == largest){
                    arr[j] =  Integer.MIN_VALUE;
                    break;
                }
            }
        }
        System.out.println(k +"th largest number " + largest);
    }
}
