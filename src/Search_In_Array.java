import java.util.Scanner;

public class Search_In_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter X: ");// X is input
        int x = sc.nextInt();
        int[] arr={10,20,30,40,50,60,70,80,90};
        boolean isFound = false;
        for(int i=0;i<arr.length;i++){
            if (x == arr[i]){
                System.out.println("Target exists in Array at index: "+i);
                isFound=true;
                break;
            }
        }

        if(!isFound){
            System.out.print("Target Does Not Exists");
        }
    }
}
