import java.util.Scanner;

public class MaxSumSubArrayOfSizeK {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i<arr.length; i++){
            arr[i] = scanner.nextInt();
        }
        int k = scanner.nextInt();
        int arr1[] = new int[n];
        int sum = 0;

        for(int i = 0; i<k; i++){
            sum += arr[i];
        }
        int max = sum;
        for(int i = k; i<n; i++){
            sum = sum + arr[i] - arr[i-k];
            if(sum > max){
                max = sum;
            }
        }
        System.out.println(max);
    }
}
