import java.util.*;
class ContainDuplicate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        System.out.println(containsDuplicate(arr));
    }

  
    public static boolean containsDuplicate(int[] arr) {
        int c = 0;
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i] == arr[j]){
                    c++;
                    return true;
                }
            }
        }
        return false;
    }
}
