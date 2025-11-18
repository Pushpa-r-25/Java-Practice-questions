package Assignment;

public class countTheDigit {
    public static void main(String[] args) {
        int n = 124596;
        int count = 0;
        while (n>0){
            count++;
            n = n/10;
        }
        System.out.println(count);
    }
}
