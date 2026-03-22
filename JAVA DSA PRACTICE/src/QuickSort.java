import java.util.ArrayList;

public class QuickSort {
    public static void main(String[] args) {
        int arr[] = new int[]{5, 3, 4, 1, 2};
//        quickSort(arr, 0, arr.length - 1);

        quickSortSelf(arr, 0, arr.length - 1);

        for (int i: arr) {
            System.out.println(i);
        }
    }

    public static void quickSortSelf(int arr[], int left, int right) {
        if (left < right) {
            int pi = partitionSelf(arr, left, right);

            quickSortSelf(arr, left, pi - 1);
            quickSortSelf(arr, pi + 1, right);
        }
    }

    public static int partitionSelf(int arr[], int left, int right) {
        int pivot = arr[left];
        int i = right + 1;

        for (int j = left; j < right; j++) {
            if (arr[j] > pivot) {
                i--;

                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        int temp = arr[i - 1];
        arr[i - 1] = arr[left];
        arr[left] = temp;

        return i - 1;
    }

    public static void quicklySort(int arr[], int left, int pivot, int right) {
        if (left >= right) {
            return;
        }
        ArrayList<Integer> leftList = new ArrayList<>();
        ArrayList<Integer> rightList = new ArrayList<>();

        for (int i = left; i <= right; i++) {
            if (arr[i] < arr[pivot]) {
                leftList.add(arr[i]);
            }
            if (arr[i] > arr[pivot]) {
                rightList.add(arr[i]);
            }
        }
        int p = left;
        int pivotElement = arr[pivot];
        int newPivot = leftList.size();
        while (!leftList.isEmpty()) {
            arr[p] = leftList.remove(0);
            p++;
        }
        arr[p] = pivotElement;
        p++;
        while (!rightList.isEmpty()) {
            arr[p] = rightList.remove(0);
            p++;
        }

        quicklySort(arr, left, left, left + newPivot);
        quicklySort(arr, left + newPivot + 1, left + newPivot + 1, right);
    }


    public static void quickSort(int arr[], int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }



    public static int partition(int arr[], int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

}