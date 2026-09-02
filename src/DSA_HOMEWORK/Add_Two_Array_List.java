package DSA_HOMEWORK;

import java.util.ArrayList;

public class Add_Two_Array_List {
    public static void main(String[] args) {
        ArrayList<Integer>  arr = new ArrayList<>();
        int carry = 1;
        arr.add(3);
        arr.add(5);
        arr.add(2);
        arr.add(7);
        int n = arr.size();
        ArrayList<Integer> arr1 = new ArrayList<>();
        arr1.add(9);
        arr1.add(2);
        arr1.add(1);

        for(int i = n-1;i>=0;i--){
            if(arr.get(i)+arr1.get(i)<=9){
                arr.add(arr.get(i)+arr1.get(i));
                carry=0;
            }
            else{

            }
        }
    }
}
