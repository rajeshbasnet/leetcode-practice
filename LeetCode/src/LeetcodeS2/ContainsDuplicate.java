package LeetcodeS2;

import java.util.HashSet;

public class ContainsDuplicate {
    public static boolean containsDuplicate(int[] nums) {
        var container = new HashSet<Integer>();

        for(int num: nums) {
            if(container.contains(num)) {
                return true;
            }

            container.add(num);
        }

        return false;
    }

    public static void main(String[] args) {
        System.out.println(containsDuplicate(new int[] {1, 2, 3, 5, 4}));
    }
}
