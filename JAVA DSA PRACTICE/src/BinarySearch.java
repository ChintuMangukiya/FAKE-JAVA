public class BinarySearch {
    public static void main(String[] args) {
        int arr[] = new int[]{100, 50, 49, 19, 15, 5, 3, 1};
        System.out.println("5 is at " + findIndex(arr, 5, arr[0] < arr[1]) + "th index.");
    }

    static int findIndex(int arr[], int val, boolean isAscending) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int mid = (left + right)/2;
            if (arr[mid] == val) {
                return mid;
            } else if ((arr[mid] > val && isAscending) || (arr[mid] < val && !isAscending)) {
                right = mid - 1;
            } else if ((arr[mid] < val && isAscending) || (arr[mid] > val && !isAscending)) {
                left = mid + 1;
            }
        }
        return -1;
    }
}
