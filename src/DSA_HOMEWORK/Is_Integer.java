package DSA_HOMEWORK;

import java.util.Scanner;

public class Is_Integer {
    public static void main(String[] args) {
        Scanner Lattu = new Scanner(System.in);
        System.out.print("Enter Number: ");
        double n = Lattu.nextDouble();
        int x = (int)n;
        if(n - x == 0) System.out.println("Is An Integer");
        else System.out.println("Is Not An Integer");
    }
}
