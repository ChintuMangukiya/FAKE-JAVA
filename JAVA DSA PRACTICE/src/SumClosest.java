import java.util.Arrays;

public class SumClosest {
    public static void main(String[] args) {
        int closestOf3Sum = threeSumClosest(new int[]{1, -2, 3, 4, 5}, 5);

        int closestOf3SumOwn = threeSumClosestOwn(new int[]{1, -2, 3, 4, 5}, 5);

        System.out.println(closestOf3SumOwn);
    }

    public static int threeSumClosestOwn(int arr[], int target) {
        Arrays.sort(arr);
        int closestSum = arr[0] + arr[1] + arr[2];

        for (int i = 0; i < arr.length - 1; i++) {
            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {
                int currentSum = arr[i] + arr[left] + arr[right];

                if (Math.abs(currentSum - target) < Math.abs(closestSum - target)) {
                    closestSum = currentSum;
                }

                if (currentSum == target) {
                    return target;
                }
                if (currentSum > target) {
                    right--;
                } else {
                    left++;
                }
            }
        }
        return closestSum;
    }

    public static int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closestSum = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int currentSum = nums[i] + nums[left] + nums[right];

                if (Math.abs(target - currentSum) < Math.abs(target - closestSum)) {
                    closestSum = currentSum;
                }

                if (currentSum < target) {
                    left++;
                } else if (currentSum > target) {
                    right--;
                } else {
                    return currentSum; // exact match
                }
            }
        }
        return closestSum;
    }

}
