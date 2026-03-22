public class Cyclic_Sort {
    public static void main(String[] args) {
        int arr[] = new int[]{5, 3, 2, 4, 1};

        sort_it_cyclically(arr);

        for (int i: arr) {
            System.out.println(i);
        }
    }
    public static void sort_it_cyclically(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            if (i + 1 != arr[i]) {
                int temp = arr[i];
                arr[i] = i + 1;
                arr[temp - 1] = temp;
            }
        }
    }
}
