import java.util.Scanner;
public class 0003_SmallArrayEle {
    static void smallestNumber(int[] ar) {
        int smallest = ar[0];
        for (int i = 1; i < ar.length; i++) {
            if (ar[i] < smallest) {
                smallest = ar[i];
            }
        }
        System.out.println(smallest);
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] ar = new int[n];
        for (int i = 0; i < ar.length; i++) {
            ar[i] = scan.nextInt();
        }
        smallestNumber(ar);
    }
}
