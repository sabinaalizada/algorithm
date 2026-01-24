package two_sum;

import java.util.Arrays;
import java.util.HashMap;

public class Main {


    public static void main(String[] args) {
        int[] nums = {8, 7, 2, 5, 3, 1};
        System.out.println(Arrays.toString(findPair3(nums, 10)));
    }

    /*

Given an unsorted integer array, find a pair with the given sum in it.

• Each input can have multiple solutions. The output should match with either one of them.

Input : nums[] = [8, 7, 2, 5, 3, 1], target = 10
Output: (8, 2) or (7, 3)

• The solution can return pair in any order. If no pair with the given sum exists, the solution should return null.

Input : nums[] = [5, 2, 6, 8, 1, 9], target = 12
Output: null

*/

   //----------------------------------------Brute Force---------------------------------------------------
    // O(n^2)
    public static int[] findPair(int[] nums, int target)
    {
        for (int i = 0; i < nums.length; i++){
            for (int j = i + 1; j < nums.length; j++){
                if (nums[i] + nums[j] == target){
                    return new int[]{nums[i], nums[j]};
                }
            }
        }
        return null;
    }
// 8, 7, 2, 5, 3, 1

    //----------------------------------------Hashing---------------------------------------------------
    // O(nlogn)

    public static int[] findPair2(int[] nums, int target)
    {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++){
            if (map.containsKey(target - nums[i])){
                return new int[]{nums[map.get(target - nums[i])], nums[i]};
            }

            map.put(nums[i], i);
        }

        return null;
    }

    //----------------------------------------using sorting---------------------------------------------------
    //O(n)

    public static int[] findPair3(int[] nums, int target)
    {
        Arrays.sort(nums);

        // 8, 7, 2, 5, 3, 1  1 2 3 4 5 7 8
        int left = 0, right = nums.length - 1;

        while (left < right){
            if (nums[left] + nums[right] == target){
                return new int[]{nums[left], nums[right]};
            }

            if (nums[left] + nums[right] < target){
                left++;
            }
            else {
                right--;
            }
        }
        return null;
    }





}
