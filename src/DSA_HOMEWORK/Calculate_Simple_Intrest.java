package DSA_HOMEWORK;
import java.util.Scanner;
public class Calculate_Simple_Intrest {
    public static void main(String[] args) {
        Scanner Tani = new Scanner(System.in);
        System.out.print("Enter Principle: ");
        double principle = Tani.nextDouble();
        System.out.print("Enter Rate of Intrest(per annum): ");
        double rate = Tani.nextDouble();
        System.out.print("Enter Time(in years): ");
        double time = Tani.nextDouble();
        double Total = (principle * rate * time) / 100;
        System.out.print("Calculated Simple Interest is: ");
        System.out.println(Total);
        System.out.print("Total Amount With Intrest: ");
        System.out.print(Total + principle);
        Tani.close();
    }
}
