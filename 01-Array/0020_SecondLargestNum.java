import java.util.*;

public class 0020_SecondLargestNum {
    public static int secondlargestNumber(int[] arr) {
        int l = Integer.MIN_VALUE;
        int sl = Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++) {
            if(arr[i]>l) {
                sl=l;
                l=arr[i];
            }
            else if(arr[i]>sl && arr[i]!=l) {
                sl=arr[i];
            }
        }
        return sl;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<arr.length; i++) {
            arr[i] = scan.nextInt();
        }

        System.out.println(secondlargestNumber(arr));
    }
}
