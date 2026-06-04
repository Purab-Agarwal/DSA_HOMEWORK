package DSA_HOMEWORK;

import java.util.Scanner;

public class Find_Out_Lies_In_Which_Quadrant {
    public static void main(String[] args) {
        Scanner quadrant = new Scanner (System.in);
        System.out.print("Enter X-Axis: ");
        int x = quadrant.nextInt();
        System.out.print("Enter Y-Axis: ");
        int y = quadrant.nextInt();
        if (x == 0 && y == 0){
            System.out.println("Origin");
        }
        else if (x == 0){
            System.out.println("Lies On Y-Axis");
        }
        else if (y == 0) {
            System.out.println("Lies On X-Axis");
        }
        else if (x>0 && y>0){
            System.out.println("First Quadrant");
        }
        else if (x<0 && y>0){
            System.out.println("Second Quadrant");
        }
        else if (x<0 && y<0){
            System.out.println("Third Quadrant");
        }
        else if (x>0 && y<0){
            System.out.println("Fourth Quadrant");
        }
    }
}
