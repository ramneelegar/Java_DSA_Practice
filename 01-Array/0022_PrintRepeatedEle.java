import java.util.*;

public class 0022_PrintRepeatedEle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        boolean found = false;
        for(int i = 1; i < n; i++) {
            if(arr[i] == arr[i - 1]) {
                if(!found) {
                    System.out.print(arr[i]);
                } else {
                    System.out.print(" " + arr[i]);
                }
                found = true;
                while(i < n - 1 && arr[i] == arr[i + 1]) {
                    i++;
                }
            }
        }

        if(!found) {
            System.out.print(-1);
        }
    }
}
