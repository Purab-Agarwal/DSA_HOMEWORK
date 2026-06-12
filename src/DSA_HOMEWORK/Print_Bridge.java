package DSA_HOMEWORK;

import java.util.Scanner;

public class Print_Bridge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        for(int l = 1;l<=2*n-1;l++){
            System.out.print("* ");
        }
        System.out.println();
        for (int i=2;i<=n;i++){
            for(int j =1;j<=n-i+1;j++){
                System.out.print("* ");
            }
            for(int k =1;k<=2*i-3;k++){
                System.out.print("  ");
            }
            for(int h =1;h<=n-i+1;h++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
