public class CeilingElement {
    public static void main(String[] args) {
        int arr[] = new int[]{5, 8, 9, 10, 1, 3, 4};

        int rotationCount = getRotationCount(arr);

        int element = 18;

//        int ansIndex = getCeilingElement(arr, element);

        int mountainIndex = getMountainIndex(arr);
//        int findInMountainArray = findInMountainIndex(arr, 3);

//        int ansIndexWithoutLength = findWithoutUsingLength(arr, element);
//
//        int floorIndex = getFloorElement(arr, element);
//
//        int ansIndexByChatGptMethod = getCeilingElementByCGmethod(arr, element);

        System.out.println("ceiling element of 40 is " + arr[rotationCount] + " at index " + rotationCount + ".");
    }

    public static int getRotationCount(int arr[]) {
        int left = 0;
        int right = arr.length - 1;
        while(left <= right) {
            int mid = (left + right) / 2;
            if (mid == arr.length - 1 || arr[mid] > arr[mid + 1]) {
                return mid + 1;
            } else if (arr[left] > arr[mid]) {
                right = right - 1;
            } else {
                left = left + 1;
            }
        }
        return 0;
    }

    public static int findInMountainIndex(int arr[], int target) {
        int left = 0;
        int right = arr.length - 1;
        int ans = -1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] > arr[mid + 1]) {
                if (arr[mid] == target) {
                    ans = mid;
                }
                right = mid;
            } else {
                if (arr[mid] == target) {
                    return mid;
                } else if (arr[mid] > target) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
        }
        return ans;
    }

    public static int getMountainIndex(int arr[]) {
        int ans = 0;
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int mid = (left + right) / 2;
            if (arr[mid] > arr[mid + 1]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public static int findWithoutUsingLength(int arr[], int element) {
        return findWithoutUsingLength(arr, element, 0, 1);
    }

    public static int findWithoutUsingLength(int arr[], int element, int start, int end) {
        int ans = -1;
        int left = start;
        int right = end;
        int first = arr[left];

        try {
            int second = arr[right];
        } catch (Exception exception) {
            return findWithoutUsingLength(arr, element, end, end--);
        }
        if (arr[left] <= element && arr[right] >= element) {
            while (left <= right) {
                int mid = (left + right) / 2;
                if (arr[mid] == element) {
                    return mid;
                }
                if (arr[mid] > element) {
                    right = mid - 1;
                } else {
                    left = left + 1;
                }
            }
        } else {
            return findWithoutUsingLength(arr, element, end, end * 2);
        }
        return ans;
    }

    public static int getFloorElement(int arr[], int element) {
        int left = 0;
        int right = arr.length;
        int ans = -1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] <= element) {
                left = mid + 1;
                ans = mid;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static int getCeilingElement(int arr[], int element) {
        int left = 0;
        int right = arr.length;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (mid < 0 || mid >= arr.length) {
                return -1;
            }
            if (arr[mid] < element) {
                left = mid + 1;
            } else if (arr[mid] == element) {
                return mid;
            } else if (arr[mid] > element) {
                if (mid > 0 && arr[mid - 1] < element) {
                    return mid;
                } else if (mid > 0 && arr[mid - 1] == element) {
                    return mid - 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    public static int getCeilingElementByCGmethod(int arr[], int element) {
        int left = 0;
        int right = arr.length - 1;
        int ans = -1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] >= element) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return ans;
    }
}