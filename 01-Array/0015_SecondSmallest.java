import java.util.Scanner;

public class 0015_SecondSmallest {
    public static int fd(int[] arr) {
        int s = Integer.MAX_VALUE;
        int ss = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < s) {
                ss = s;
                s = arr[i];
            }
            else if (arr[i] > s && arr[i] < ss) {
                ss = arr[i];
            }
        }
        return ss == Integer.MAX_VALUE ? -1 : ss;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(fd(arr));
    }
}
