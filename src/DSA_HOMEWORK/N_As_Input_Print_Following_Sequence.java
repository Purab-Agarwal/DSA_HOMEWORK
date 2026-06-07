package DSA_HOMEWORK;

import java.util.Scanner;

public class N_As_Input_Print_Following_Sequence {
    public static void main(String[] args) {
        Scanner sb = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sb.nextInt();
        int a=1,d=1;
        int x=n,y=1;
        for(int i=1; i<=n; i++){
            System.out.println(a);
            System.out.println(x);
            a = a+d;
            x = x-y;
        }
    }
}
