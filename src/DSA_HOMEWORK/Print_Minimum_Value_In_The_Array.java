package DSA_HOMEWORK;

public class Print_Minimum_Value_In_The_Array {
    public static void main(String[] args) {
        int[] arr ={-8,7,-99,55,74,89,65};
        int min = arr[0];

        for(int i=0;i<arr.length;i++){
            if(min>arr[i]) min = arr[i];
        }
        System.out.print(min);
    }
}
