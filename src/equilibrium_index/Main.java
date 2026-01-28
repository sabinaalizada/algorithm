package equilibrium_index;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


/*

Given an integer array, return all equilibrium index in it. For an array `A[0..n-1]`, index `i` is an equilibrium index if the sum of elements of subarray `A[0…i-1]` is equal to the sum of elements of subarray `A[i+1…n-1]`.

Input : [0, -3, 5, -4, -2, 3, 1, 0]
Output: {0, 3, 7}
Explanation: For each index `i` in the output, A[0] + A[1] + … + A[i-1] = A[i+1] + A[i+2] + … + A[n-1]

Input : [-7, 3, 7, -3, 1]
Output: {4}
Explanation: `n-1` is an equilibrium index if A[0] + A[1] + … + A[n-2] sums to 0.

Input : [1, 2, -4, 2]
Output: {0}
Explanation: 0 is an equilibrium index if A[1] + A[2] + … + A[n-1] sums to 0.

*/
public class Main {
    public static void main(String[] args) {
        List<Integer> list = List.of(0, -3, 5, -4, -2, 3, 1, 0);
        System.out.println(findEquilibriumIndex(list));

    }

    //O(n)
    public static Set<Integer> findEquilibriumIndex(List<Integer> nums)
    {
        Set<Integer> indices = new HashSet<>();

        int sum = 0;

        for (Integer num : nums) {
            sum += num;
        }

        int leftSum = 0;

        for (int i = 0; i < nums.size(); i++) {
            int rightSum = sum - leftSum - nums.get(i);

            if (leftSum == rightSum) {
                indices.add(i);
            }

            leftSum += nums.get(i);
        }


        return indices;
    }
}
