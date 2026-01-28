package majority_element;

import java.util.HashMap;
import java.util.Map;

/*

Given an integer array of size `n`, return the element which appears more than `n/2` times. Assume that the input always contain the majority element.

Input : [2, 8, 7, 2, 2, 5, 2, 3, 1, 2, 2]
Output: 2

Input : [1, 3, 1, 1]
Output: 1

*/
public class Main {
    public static void main(String[] args) {
        int[] nums = {2, 8, 7, 2, 2, 5, 2, 3, 1, 2, 2};
        System.out.println(findMajorityElement(nums));
    }

    //O(n^2)
    public static int findMajorityElement(int[] nums) {
        int times = nums.length / 2;

        for (int num : nums) {
            int count = 0;
            for (int i : nums) {
                if (num == i) {
                    count++;
                }
            }
            if (count > times) {
                return num;
            }
        }
        return -1;
    }

    //O(n)
    public static int findMajorityElement2(int[] nums) {

        int times = nums.length / 2;

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1); //getOrDefault(i,1)+1
            }else {
                map.put(num, 1);
            }
        }

        for (Map.Entry<Integer, Integer> entry: map.entrySet()){
            if (entry.getValue() > times){
                return entry.getKey();
            }
        }
        return -1;
    }

    //Boyer–Moore majority vote algorithm O(n)
    public static int findMajorityElement3(int[] nums) {

        int m = -1;
        
        int i = 0;

        for (int j = 0; j < nums.length; j++) {
            if (i==0){
                m = nums[j];

                i=1;
            }
            else if (m == nums[j]){
                i++;
            }else {
                i--;
            }
        }
        return m;
    }
}
