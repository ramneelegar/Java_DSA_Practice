import java.util.Scanner;

class MinMaxSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        long total = 0;

        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
            total = total + arr[i];
        }

        long min = Long.MAX_VALUE;
        long max = Long.MIN_VALUE;

        for (int i = 0; i < 5; i++) {
            long sum = total - arr[i];
            if (sum < min) {
                min = sum;
            }
            if (sum > max) {
                max = sum;
            }
        }
        System.out.println(min + " " + max);
    }
}
