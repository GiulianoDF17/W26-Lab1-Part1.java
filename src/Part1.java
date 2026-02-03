import java.util.Arrays;

public class Part1 {
    public static int maxArea(int[] height){
        int i = 0;
        int j = height.length - 1;
        int maxArea = 0;

        while (i < j){
            int curHeight;

            if(height[i] < height[j]){
                curHeight = height[i];
            }else{
                curHeight = height[j];
            }

            int curWidth = j - i;
            int curArea = curHeight * curWidth;

            if(curArea > maxArea){
                maxArea = curArea;
            }

            if(height[i] < height[j]){
                i++;
            }else{
                j--;
            }

        }
        return maxArea;
    }
    public static int closestToTarget(int[] nums, int target){
        Arrays.sort(nums);
        int closest = nums[0] + nums[1] + nums[2];

        for(int i = 0; i < nums.length - 2; i++) {
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (Math.abs(target - sum) < Math.abs(target - closest)) {
                    closest = sum;
                }

                if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return closest;
    }
}
