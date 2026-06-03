package DSA_HOMEWORK;

import java.util.Scanner;

public class Profit_Loss {
    public static void main(String[] args) {
        Scanner Price = new Scanner(System.in);
        System.out.print("Enter Cost Price: ");
        double cp = Price.nextDouble();
        System.out.print("Enter Selling Price: ");
        double sp = Price.nextDouble();

        if(sp > cp) {
            double Profit = sp - cp;
            System.out.println("Profit is: " + (Profit));
            System.out.println("Profit Percent: " + (Profit*100/cp) + "%");
        }
        else if (sp < cp) {
            double Loss = cp - sp;
            System.out.println("Loss is: " + (Loss));
            System.out.println("Loss Percentage: " + (Loss*100/cp) + "%");
        }
        if (sp == cp) System.out.println("No Profit , No Loss");
    }

}
