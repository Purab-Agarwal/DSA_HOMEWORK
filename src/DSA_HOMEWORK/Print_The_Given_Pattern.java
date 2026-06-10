package DSA_HOMEWORK;

import java.util.Scanner;

public class Print_The_Given_Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        for(int i = 1; i<=n;i++){
            for(int j=1; j<=i;j++){
                System.out.print((char)(i+64)+" ");
                }
            System.out.println();
            }
        }
    }

