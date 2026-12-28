import java.util.*;

class FloydsTrianglePattern {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Write your code here
        int n=scanner.nextInt();
        int t =0;
        for(int i =1; i<=n;i++){
            for(int j =1; j<=i; j++){
                t = t+1;
                System.out.print(t+ " ");
            }
            System.out.println();
        }
    }
}
