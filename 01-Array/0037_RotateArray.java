import java.util.*;
class RotateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int k = sc.nextInt();
        int arr[] = new int[a];
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        k=k%a;
        for(int i=a-k; i<a; i++){
            System.out.print(arr[i]+" ");
        }
        for(int i=0; i<a-k; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
