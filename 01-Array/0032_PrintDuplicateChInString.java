import java.util.Scanner;

class PrintDuplicateChInString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        boolean found = false;
        for (char ch = 'a'; ch <= 'z'; ch++) {
            int count = 0;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == ch) {
                    count++;
                }
            }

            if (count > 1) {
                System.out.println(ch + ", count = " + count);
                found = true;
            }
        }
        if (found == false) {
            System.out.println("No Duplicate Characters Found.");
        }
    }
}
