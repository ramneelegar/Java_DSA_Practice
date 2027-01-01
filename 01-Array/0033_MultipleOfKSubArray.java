import java.util.Scanner;

class MultipleOfKSubArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        boolean found = false;
        for (int len = 1; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                boolean valid = true;
                for (int j = i; j < i + len; j++) {
                    if (arr[j] % k != 0) {
                        valid = false;
                        break;
                    }
                }
                if (valid) {
                    found = true;
                    for (int j = i; j < i + len; j++) {
                        System.out.print(arr[j]);
                        if (j < i + len - 1) {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
            }
        }
        if (!found) {
            System.out.println("None");
        }
    }
}
