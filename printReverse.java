package Assignment;

public class printReverse {
    public static void main(String[] args) {
        int n = 5;
        int i = 1;

        while (i <= n) {
            int j = i;
            while (j >= 1) {
                System.out.print(j + " ");
                j--;
            }
            System.out.println();
            i++;
        }
    }
}
