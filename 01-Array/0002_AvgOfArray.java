import java.util.Scanner;
public class 0002_AvgOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];

        for(int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        float total = 0;
        for(int i = 0; i < N; i++) {
            total += arr[i];
        }
        float avg = total / N;
        System.out.printf("%.2f", avg);
    }
}
