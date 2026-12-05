import java.util.Scanner;
public class 0004_AbsoluteArraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];

        for(int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int total = 0;
        for(int i = 0; i < N; i++) {
            total += Math.abs(arr[i]);
        }
        System.out.print(total);
    }
}
