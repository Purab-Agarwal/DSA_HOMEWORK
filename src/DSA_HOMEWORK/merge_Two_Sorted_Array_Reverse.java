package DSA_HOMEWORK;

public class merge_Two_Sorted_Array_Reverse {
    public static void main(String[] args) {
        int[] a={2,5,6,9,20};
        int[] b={1,3,4,5,7,8};
        merge(a,b);
        }
    public static void merge(int[] a,int[] b) {
        int n = a.length;
        int m = b.length;
        int[] ans = new int[n + m];

        int i = n - 1;
        int j = m - 1;
        int k = 0;

        while (i >= 0 && j >= 0) {
            if (a[i] > b[j]) {
                ans[k++] = a[i--];
            } else {
                ans[k++] = b[j--];
            }
        }
        while (i >= 0) {
            ans[k++] = a[i--];
        }
        while (j >= 0) {
            ans[k++] = b[j--];
        }
        for (int ele : ans) {
            System.out.print(ele + " ");
        }
    }
}

