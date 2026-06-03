package DSA_HOMEWORK;

import java.util.Scanner;

public class Divisible_By_5_Or_3 {
    public static void main(String[] args) {
        Scanner divisible = new Scanner (System.in);
        System.out.print("Enter Value: ");
        int n = divisible.nextInt();
        if (n % 5 == 0  ||  n % 3 == 0){
            System.out.println("Divisible by 5 or 3");
        }
        else System.out.println("Not Divible By 5 or 3");
    }
}
