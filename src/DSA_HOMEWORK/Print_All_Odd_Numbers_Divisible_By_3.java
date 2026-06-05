package DSA_HOMEWORK;

public class Print_All_Odd_Numbers_Divisible_By_3 {
    public static void main(String[] args) {
        for (int i = 1; i<=100; i++){
            if(i%3==0 && i%2==1){
                System.out.print(i +" ");
            }
        }
        System.out.println();
        // An extra method
        for (int i = 3; i<=100; i = i+6){
            System.out.print(i + " ");
        }
    }
}
