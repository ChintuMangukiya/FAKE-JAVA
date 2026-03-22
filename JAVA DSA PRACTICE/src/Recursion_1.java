public class Recursion_1 {
    public static void main(String[] args) {
        int a[] = new int[]{1, 2, 3, 6, 8};

        System.out.println(findIndexOf(a, 3, 0));
        System.out.println(checkIfSorted(a, 1));
    }
    public static int findIndexOf(int arr[], int element, int index) {
        return arr[index] == element ? index : findIndexOf(arr, element, ++index);
//        return -1;
    }
    public static boolean checkIfSorted(int arr[], int index) {
        if (arr.length == 1 || index == arr.length - 1) {
            return true;
        }
        return arr[index] > arr[index - 1] ? checkIfSorted(arr, ++index) : false;
//        }
//        return false;
    }
}
