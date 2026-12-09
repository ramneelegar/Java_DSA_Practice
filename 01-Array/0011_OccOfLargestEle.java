import java.util.Scanner;

public class 0011_OccOfLargestEle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int arr[] = new int[N];

        for(int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        int l = arr[0];

        for(int i = 1; i < N; i++) {
            if(arr[i] > l) {
                l = arr[i];
            }
        }

        int count = 0;

        for(int i = 0; i < N; i++) {
            if(arr[i] == l) {
                count++;
            }
        }

        System.out.print(count);
    }
}
