import java.util.Scanner;

public class 0010_LastOccIndexFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        int x = scanner.nextInt();
        int y = -1;
        for (int i = n - 1; i >= 0; i--) {
            if (arr[i] == x) {
                y = i;
                break;
            }
        }
        System.out.print(y);
    }
}
