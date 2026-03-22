public class MissingPositive {
    public static void main(String[] args) {
        int arr[] = new int[]{3,0,1};

        int missingNumber = missingNumber(arr);

        System.out.println(missingNumber);
    }
    public static int missingNumber(int[] nums) {
//        for (int i = 0; i < nums.length; i++) {
//                if (nums[i] < nums.length && nums[i] != i) {
//                    int correctIndex = nums[i];
//                    int temp = nums[correctIndex];
//                    nums[correctIndex] = nums[i];
//                    nums[i] = temp;
//                    i--;
//                }
//        }
        int i = 0;
        while (i < nums.length) {
            int correctIndex = nums[i] - 1;

            if (nums[i] >= 1 && nums[i] <= nums.length && nums[i] != nums[correctIndex]) {
                int temp = nums[correctIndex];
                nums[correctIndex] = nums[i];
                nums[i] = temp;
            } else {
                i++;
            }
        }
        int missingNumber = nums.length;
        int left = 0;
        int right = nums.length - 1; // 3
        while (left <= right) {
            int mid = (left + right) / 2; // 1
            if (nums[mid] != mid) {
                missingNumber = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return missingNumber;
    }
}
