package solutions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class _2295ReplaceElementsInAnArray {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, List<Integer>> indices = new HashMap<>();
        for (int i = 0; i < n; i++) {
            if (indices.containsKey(nums[i])) {
                indices.get(nums[i]).add(i);
            } else {
                List<Integer> list = new ArrayList<>();
                list.add(i);
                indices.put(nums[i], list);
            }
        }
        for (int[] operation : operations) {
            int replaceFrom = operation[0];
            int replaceTo = operation[1];
            if (!indices.containsKey(replaceTo)) {
                indices.put(replaceTo, new ArrayList<>());
            }
            for (Integer idx : indices.get(replaceFrom)) {
                nums[idx] = replaceTo;
                indices.get(replaceTo).add(idx);
            }
            indices.remove(replaceFrom);
        }
        return nums;
    }


}
