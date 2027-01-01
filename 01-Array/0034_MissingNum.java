import java.util.Scanner;
class MissingNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n - 1];
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total = total + i;
        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        int missing = total - sum;
        System.out.println(missing);
        sc.close();
    }
}
