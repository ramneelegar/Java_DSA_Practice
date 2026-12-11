import java.util.Scanner;

public class 0013_MinPairSum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int n = s.nextInt();
        int arr[] = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = s.nextInt();
        }

        int sa = Integer.MAX_VALUE;
        int ss = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++){
            if(arr[i] < sa){
                ss = sa;
                sa = arr[i];
            }
            else if(arr[i] < ss && arr[i] != sa){
                ss = arr[i];
            }
        }

        System.out.println(sa + ss);
    }
}
