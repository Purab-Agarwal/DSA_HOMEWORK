package DSA_HOMEWORK;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Calculate_total_surface_area_of_a_cuboid {
    public static void main(String[] args) {
        Scanner Laddu = new Scanner(System.in);
        System.out.print("Enter Length: ");
        double length = Laddu.nextDouble();
        System.out.print("Enter Breadth: ");
        double breadth = Laddu.nextDouble();
        System.out.print("Enter Height: ");
        double height = Laddu.nextDouble();
        double tsa = (2*(length*breadth+breadth*height+length*height));
        System.out.print("The Total Surface Area is: ");
        System.out.println(tsa);
    }
}
