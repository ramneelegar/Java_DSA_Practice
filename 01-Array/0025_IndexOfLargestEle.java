import java.util.Scanner;

class 0025_IndexOfLargestEle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int arr [] = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = scanner.nextInt();
        }
        int j =0;
        int mx = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            if(arr[i] > mx ){
                mx = arr[i];
                // in = i;
            }
        }//System.out.print(arr[in]);
        for(int i=0; i<n; i++){
            if(arr[i]== mx){
                System.out.print(i);
            }
        }
    }
}
