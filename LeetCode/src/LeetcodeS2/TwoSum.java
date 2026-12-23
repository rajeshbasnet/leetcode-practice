package LeetcodeS2;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        var hashContainer = new HashMap<Integer, Integer>();

        for (int num : nums) {
            if (num > target) {
                continue;
            }

            int subtraction = Math.abs(target - num);

            if (hashContainer.containsKey(subtraction)) {
                var value = hashContainer.get(subtraction);
                return new int[]{subtraction, value};
            } else {
                hashContainer.put(num, subtraction);
            }
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{15, 7, 2, 11}, 9)));
    }
}
