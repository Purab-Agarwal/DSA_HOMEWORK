package DSA_HOMEWORK;

public class Multiply_Odd_Index_By2_And_Add_Even_by10 {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60,70,80,90,100};
//        for(int i =0;i<arr.length;i++){
//            if(i%2==0){
//                System.out.print(10+arr[i] +" ");
//            }
//            else{
//                System.out.print(2*arr[i] +" ");
//            }
//        }
        print(arr);
        for(int i=0;i<arr.length;i++){
            if(i%2==1){
                arr[i] = arr[i] * 2;
            }
            else arr[i] = arr[i] + 10;
        }
        print(arr);
    }
    public static void print(int[] arr){
        for(int i =0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
        System.out.println();
    }
}