public class BinarySearchIn2DArrays {
    public static void main(String[] args) {
        int arr[][] = new int[][]{
                {1, 6, 11, 16},
                {2, 7, 12, 17},
                {3, 8, 13, 18},
                {4, 9, 14, 19},
                {5, 10, 15, 20}
        };
        int arr1[] = new int[]{
                1,2,3
        };
//        arr1.length = 3;

//        int arr2[][] = new int[][]{
//                {1, 2, 3},
//                {4, 5, 6},
//                {7, 8, 9}
//        };
//        int searchIndices[] = search2DArray(arr, 5);
//        int searchIndices[] = searchInvalid2DArray(arr, 16);
        int searchIndices[] = searchInvalid2DArray(arr, 14);
        for (int i:
             searchIndices) {
            System.out.println(i);
        }
    }

    public static int[] search2DArray(int arr[][], int target) {
        int left = 0;
        int right = arr.length - 1;
        int innerLeft = 0;
        int innerRight = 0;
        int mid = 0;
        while (left <= right) {
            mid = (left + right) / 2;
            int length = arr[mid].length - 1;
            if (arr[mid][length] >= target && arr[mid][0] <= target) {
                innerLeft = 0;
                innerRight = arr[mid].length;
                while (innerLeft <= innerRight) {
                    int innerMid = (innerLeft + innerRight) / 2;
                    if (arr[mid][innerMid] > target) {
                        innerRight = innerRight - 1;
                    } else if (arr[mid][innerMid] < target) {
                        innerLeft = innerLeft + 1;
                    } else {
                        return new int[]{mid, innerMid};
                    }
                }
                left = left + 1;
                right = right - 1;
            } else if (arr[mid][0] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return new int[]{};
    }

    public static int[] searchInvalid2DArray(int arr[][], int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int length = arr[left].length - 1;
            if (arr[right][0] <= target) {
                int foundIndex = binarySearch(arr[right], target);
                if (foundIndex != -1) {
                    return new int[]{right, foundIndex};
                }
            }
            if (arr[left][length] >= target) {
                int foundIndex = binarySearch(arr[left], target);
                if (foundIndex != -1) {
                    return new int[]{left, foundIndex};
                }
            }
            left++;
            right--;
        }
        return new int[]{};
    }

    public static int binarySearch(int arr[], int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] > target) {
                right = mid - 1;
            } else if (arr[mid] == target) {
                return mid;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }
}
