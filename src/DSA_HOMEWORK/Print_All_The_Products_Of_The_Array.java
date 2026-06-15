package DSA_HOMEWORK;

public class Print_All_The_Products_Of_The_Array {
    public static void main(String[] args) {
        int[] arr={5,6,8,9,5,4,7};
        int Product=1;
        for(int i =0;i<arr.length;i++){
            Product = Product * arr[i];
        }
        System.out.print(Product);
    }
}
