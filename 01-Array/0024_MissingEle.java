import java.util.Scanner;

public class 0024_MissingEle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        int arr[] = new int[size];
        for(int i=0; i<size; i++){
            arr[i] = scanner.nextInt();
        }
        int sum =0;
        // int sum =n+1;
        for(int i=0; i<arr.length; i++){
            sum +=arr[i];
            // if(arr[i] != i){
            //     System.out.print(i);
            // }
        }
        int sum2 =(size+2) *(size+1)/2;
        System.out.println(sum2-sum);
        // findMissingElement(arr);
    }
}
