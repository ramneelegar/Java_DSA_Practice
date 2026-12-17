import java.util.*;

public class 0021_SmallestRepeatingNum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = scanner.nextInt();
        int arr[] = new int[N];

        for(int i=0; i<N; i++){
            arr[i] = scanner.nextInt();
        }

        int i=0;
        int small=Integer.MAX_VALUE;
        int j=0;
        int r=0;
        int z=0;
        //int brr[] = new int[count];

        for(i=0; i<N-1; i++){
            int count=0;
            for(j=i+1; j<N; j++){
                if(arr[i] == arr[j]){
                    // small = small+ arr[i];
                    count+=1;
                    // brr[j]= arr[i];
                    // j++;
                }
            }
            if(small>count && count != 0){
                small=count;
                r=arr[i];
                z=count;
            }
        }

        if(z==0){
            System.out.println("-1");
        }else{
            System.out.println(r);
        }
    }
}
