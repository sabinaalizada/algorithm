package sort_binary_array;

public class Main {
    /*

Given a binary array, in-place sort it in linear time and constant space. The output should contain all zeroes, followed by all ones.

Input : [1, 0, 1, 0, 1, 0, 0, 1]
Output: [0, 0, 0, 0, 1, 1, 1, 1]

Input : [1, 1]
Output: [1, 1]

*/
    public static void main(String[] args) {
        int[] arr = {1, 0, 1, 0, 1, 0, 0, 1};
        sortArray(arr);

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");
        }
    }

    //------------------------------------------Counting sorting------------------------------------
    // O(n)
    public static void sortArray(int[] nums) {
        int n = nums.length;

        int max = nums[0];
        for (int i = 1; i < n; i++) {
            if (max < nums[i]) {
                max = nums[i];
            }
        }

        int[] aux = new int[10];


        for (int i = 0; i < n; i++) {
            aux[nums[i]]++;
        }

        for (int i = 1; i < aux.length; i++) {
            aux[i]=aux[i]+aux[i-1];
        }

        int[] temp = new int[n];

        for (int i = 0; i <n; i++) {
            temp[aux[nums[i]]-1]=nums[i];
            aux[nums[i]]--;
        }

        for (int i = 0; i < n; i++) {
            nums[i]=temp[i];
        }

    }
}
