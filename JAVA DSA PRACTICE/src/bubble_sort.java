public class bubble_sort {
    public static void main(String[] args) {
        int i[] = new int[]{3, 4, 1, 2, 5};

        sort_it_bubbly(i);

        for (int k: i) {
            System.out.println(k);
        }
    }
    public static void sort_it_bubbly(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j < arr.length - i; j++) {
                if (arr[j] < arr[j - 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                }
            }
        }
    }
}
