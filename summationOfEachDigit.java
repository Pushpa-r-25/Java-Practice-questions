package Assignment;

public class summationOfEachDigit {
    public static void main(String[] args) {
        int n = 786409;
        int sum = 0;
        while (n>0){
            int r = n%10;
            sum = sum+r;
            n = n/10;
        }
        System.out.println(sum);
    }
}
