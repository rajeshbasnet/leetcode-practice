package LeetcodeS2;

import java.util.*;

public class TopKFrequentElements {
    public static int[] getTopKFrequentElements(int[] nums, int k) {
        if (nums.length == k) {
            return nums;
        }

        Map<Integer, Integer> container_ = new HashMap<>();

        for (int n : nums) {
            container_.compute(n, (key, value) -> value == null ? 1 : value + 1);
        }

        Queue<Integer> queue = new PriorityQueue<>((a, b) -> container_.get(a) - container_.get(b));

        for (int key : container_.keySet()) {
            queue.add(key);

            if (queue.size() > k) {
                queue.poll();
            }
        }


        int[] frequentEl_ = new int[k];
        for (int i = 0; i < k; i++) {
            frequentEl_[i] = queue.poll();
        }

        return frequentEl_;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(getTopKFrequentElements(new int[]{1, 1, 1, 2, 2, 3}, 2)));
    }
}
