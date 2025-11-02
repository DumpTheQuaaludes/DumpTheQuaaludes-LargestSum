
import java.util.List;

public class LargestSum {
    /**
     * Get the largest possible sum that can be obtained from a pair of values in the list. A number can't be added
     * to itself, unless there are duplicates.
     *
     * @param nums a list of ints.
     * @return the largest possible sum of separate numbers from nums.
     */
    public int bigSum(List<Integer> nums)
    {
        nums.sort(null);

        Integer highest_value = nums.get(nums.size() - 1);
        nums.remove(nums.size() - 1);
        Integer second_highest = nums.get(nums.size() - 1);
        nums.remove(nums.size() - 1);

        return highest_value + second_highest;
    }
}