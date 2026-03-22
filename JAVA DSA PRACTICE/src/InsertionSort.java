public class InsertionSort {
    public static void main(String[] args) {
        int i[] = new int[]{4, 3, 5, 1, 2};

        sort_it_insertionally(i);

        for (int k: i) {
            System.out.println(k);
        }
    }
//    public static void sort_it_insertionally(int arr[]) {
//        for (int i = 1; i < arr.length; i++) {
//            for (int j = 0; j < i; j++) {
//                if (arr[j] > arr[i]) {
//                    int temp = arr[j];
//                    arr[j] = arr[i];
//                    arr[i] = temp;
//                }
//            }
//        }
//    }

    public static void sort_it_insertionally(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int elementToBeInserted = arr[i];
            int j = i - 1;
            while (j > -1 && arr[j] > elementToBeInserted) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = elementToBeInserted;
        }
    }
}
