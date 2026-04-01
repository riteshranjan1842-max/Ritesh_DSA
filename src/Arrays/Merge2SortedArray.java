package Arrays;

public class Merge2SortedArray {
    static void main() {
        int[] a = {2, 5, 6, 9,20};
        int[] b = {1, 3, 4, 5, 5, 7, 8};
        int[] c = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            c[k++] = (a[i]<b[j]? a[i++] : b[j++]);
        }
        while (j < b.length)
            c[k++] = b[j++];
        while (i < a.length)
            c[k++] = a[i++];

        for (int ele : c) {
            System.out.print(ele + " ");
        }
    }
}

