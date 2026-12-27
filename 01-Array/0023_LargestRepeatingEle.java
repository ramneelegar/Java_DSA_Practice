import java.util.Scanner;

public class 0023_LargestRepeatingEle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        int arr[] = new int[N];
        for(int i = 0; i<N; i++){
            arr[i] = scanner.nextInt();
        }
        int count = 0;
        int max = 0;
        int u = 0;
        for(int i = 0; i<N-1; i++){
            if(arr[i] == arr[i+1]){
                count +=1;
            }
            if(max<count){
                max = count;
                u=i;
            }
        }
        if(count == 0){
            System.out.println("-1");
        }else
        {
            System.out.println(arr[u]);
        }
    }
}
