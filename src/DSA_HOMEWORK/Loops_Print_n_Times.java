package DSA_HOMEWORK;

import java.util.Scanner;

public class Loops_Print_n_Times {
    public static void main(String[] args) {
        Scanner loop = new Scanner (System.in);
        System.out.print("Enter Value: ");
        int n = loop.nextInt();
        for (int i = 1; i<=n; i++ ){
            System.out.println("Purab");
        }
    }
}
