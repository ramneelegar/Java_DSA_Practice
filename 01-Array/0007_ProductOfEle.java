import java.util.Scanner;
public class 0007_ProductOfEle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        int arr[] = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = scanner.nextInt();
        }
        int a = calculateProduct(arr);
        System.out.print(a);
    }

    public static int calculateProduct(int[] arr) {
        int Mul = 1;
        for (int i = 0; i < arr.length; i++) {
            Mul = Mul * arr[i];
        }
        return Mul;
    }
}
