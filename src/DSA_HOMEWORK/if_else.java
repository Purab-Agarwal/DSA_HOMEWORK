package DSA_HOMEWORK;

import java.util.Scanner;

public class if_else {
    public static void main(String[] args) {
        Scanner jhandu = new Scanner(System.in);
        System.out.print("Enter Value: ");
        int tappu = jhandu.nextInt();
        if(tappu%5 == 0){
            System.out.println("Divisible By 5");
        }
        else{
            System.out.println("Not Divisible By 5");
        }
    }
}
