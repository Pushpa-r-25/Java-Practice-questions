package Assignment;

import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int f = 1;
       int i = 1;
       while (i<=n){
           f = f*i;
           i++;
       }
        System.out.println("Factorial of "+n+ " is "+f);
    }
}
