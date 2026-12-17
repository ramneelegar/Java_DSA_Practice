import java.util.*;

public class 0018_IndexOfK {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int arr[] = new int[n];

        for(int i=0; i<arr.length; i++){
            arr[i] = scanner.nextInt();
        }

        int k = scanner.nextInt();
        System.out.println(f(arr,k));
    }

    public static int f(int[] arr, int k){
        for(int i=0; i<arr.length; i++){
            if(arr[i]==k){
                return i;
            }
        }
        return -1;
    }
}
