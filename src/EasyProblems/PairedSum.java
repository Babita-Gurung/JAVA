package EasyProblems;

public class PairedSum {
    public static int[] pairedSum(int[] nums, int target) {
        int left = 0, right = nums.length - 1, sum;

        for (int i = 0; i < nums.length; i++) {
            sum = nums[left] + nums[right];

            if (left == right) {
                return new int[]{};
            } else if (sum < target) {
                left += 1;
            } else if (sum > target) {
                right -= 1;
            }
        }
        return new int[]{left, right};
    }
}