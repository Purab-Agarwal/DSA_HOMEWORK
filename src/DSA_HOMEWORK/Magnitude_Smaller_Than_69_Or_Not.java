package DSA_HOMEWORK;

import java.util.Scanner;

public class Magnitude_Smaller_Than_69_Or_Not {
    public static void main(String[] args) {
        Scanner mod = new Scanner(System.in);
        System.out.print("Enter Value: ");
        int n = mod.nextInt();
        if (n < 0) n = -n;
        if (n < 64) System.out.println("Magnitude Is Smaller Than 69 ");
        if (n > 64) System.out.println("Magnitude Is Bigger Than 69");
    }
}
