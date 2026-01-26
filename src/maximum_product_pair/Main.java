package maximum_product_pair;

import java.util.Arrays;

/*

Given an integer array, find a pair with the maximum product in it.

Each input can have multiple solutions. The output should match with either one of them.

Input : [-10, -3, 5, 6, -2]
Output: (-10, -3) or (-3, -10) or (5, 6) or (6, 5)

Input : [-4, 3, 2, 7, -5]
Output: (3, 7) or (7, 3)

If no pair exists, the solution should return null.

Input : [1]
Output: null

*/

public class Main {
    public static void main(String[] args) {
        int[] a = {-10, -3, 5, 6, -2};
        System.out.println(Arrays.toString(findPair(a)));
    }

    // O(nlogn)
    public static int[] findPair(int[] nums)
    {
        Arrays.sort(nums);

        if (nums.length >1){
            int max1 =  nums[nums.length-2] * nums[nums.length-1];

            int max2 =  nums[0] * nums[1];

            if (max1 > max2){
                return new int[] {nums[nums.length-2],nums[nums.length-1]};
            }else {
                return new int[] {nums[0],nums[1]};
            }
        }

        return null;
    }

    // O(n)
    public static int[] findPair2(int[] nums){
        if (nums == null || nums.length < 2) {
            return null;
        }

        int max1 = nums[0], max2 = Integer.MIN_VALUE;
        int min1 = nums[0], min2 = Integer.MAX_VALUE;

        for (int num : nums) {
            if (num > max1){
                max2 = max1;  // max2=max_val
                max1 = num; // max1=-10
            }else if (num > max2){///
                max2 = num;
            }

            if (num < min1){ //
                min2 = min1;
                min1 = num;
            }else if (num < min2){
                min2 = num;
            }
        }

        if (max1 * max2 > min1 * min2){
            return new int[] {max1,max2};
        }else {
            return new int[] {min1,min2};
        }
    }


}
