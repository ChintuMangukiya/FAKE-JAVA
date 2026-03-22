public class MergeSort {
    public static void main(String[] args) {
        int arr[] = new int[]{90, 12, 14, 21, 390, 2219, 21};

        mergeSort(arr, 0, arr.length - 1);

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    public static void mergeSort(int arr[], int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left)/2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);

        merge(arr, left, mid, right);
    }

    public static void merge(int arr[], int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int sortedArray1[] = new int[n1];
        int sortedArray2[] = new int[n2];
        int k = 0;
        for (int i = left; i <= mid; i++) {
            sortedArray1[k] = arr[i];
//            i = i + 1;
            k++;
        }
        k = 0;
        for (int j = mid; j < right; ) {
            sortedArray2[k] = arr[j + 1];
            j = j + 1;
            k++;
        }
//        System.out.println("");

        while (n1 > 0 || n2 > 0) {
            if (n1 > 0 && (n2 == 0 || sortedArray1[n1 - 1] > sortedArray2[n2 - 1])) {
                arr[right] = sortedArray1[n1 - 1];
                n1--;
            } else {
                arr[right] = sortedArray2[n2 - 1];
                n2--;
            }
            right--;
        }
    }
}


/*
    1,3,2,6,4


1,3,2, 6,4
1,3 2 6 4

1 3 2 6 4

1,3 2,6 4



* */