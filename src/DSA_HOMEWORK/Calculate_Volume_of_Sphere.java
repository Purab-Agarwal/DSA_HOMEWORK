package DSA_HOMEWORK;

import java.util.Scanner;

public class Calculate_Volume_of_Sphere {
    public static void main(String[] args) {
        Scanner Jhandu = new Scanner(System.in);
        System.out.print("Enter Radius: ");
        double radius = Jhandu.nextDouble();
        double r =((4.0/3.0) * 3.14 * radius * radius * radius);
        System.out.print("Volume of Sphere is: ");
        System.out.println(r);
    }
}
