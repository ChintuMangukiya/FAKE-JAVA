public class SelectionSor {
    public static void main(String[] args) {
        int i[] = new int[]{2, 9, 5, 10, 1};

        sort_it_selectly(i);

        for (int k: i) {
            System.out.println(k);
        }
    }
    public static void sort_it_selectly(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            int maxIndex = 0;
            for (int j = 0 ; j < arr.length - i; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }
            int temp = arr[maxIndex];
            arr[maxIndex] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }
    }
}
