import java.util.Scanner;
public class 0009_SumStillMiddle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        calculateSum(arr, n);
    }

    public static void calculateSum(int[] arr, int n) {
        int sum = 0;
        for (int i = 0; i < n / 2; i++) {
            sum += arr[i];
        }
        System.out.print(sum);
    }
}
