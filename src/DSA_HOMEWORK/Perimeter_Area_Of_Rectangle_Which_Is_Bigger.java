package DSA_HOMEWORK;

import java.util.Scanner;

public class Perimeter_Area_Of_Rectangle_Which_Is_Bigger {
    public static void main(String[] args) {
        Scanner rectangle = new Scanner (System.in);
        System.out.print("Enter Frist Value(Length): ");
        int l = rectangle.nextInt();
        System.out.print("Enter Second Value(Width): ");
        int w = rectangle.nextInt();
        int p = 2*(l+w);
        int a = l*w;
        System.out.println("Perimeter Is: " + p);
        System.out.println("Area Is: " + a);
        if (a>p){
            System.out.println("Area Is Bigger");
        }
        else if (p>a){
            System.out.println("Perimeter Is Bigger");
        }
        else System.out.println("Both Are Equal");
    }
}
