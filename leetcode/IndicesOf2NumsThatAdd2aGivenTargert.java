import java.util.HashMap;
import java.util.Map;

class IndicesOf2NumsThatAdd2aGivenTargert {

    // brute force
    public static int[] twoSumBruteForce(int[] nums, int target) {
        // base case
        if (nums == null || nums.length == 0) return nums;

        // use 2 for loops to track the different numbers, runtime O(n2)
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                // compare and sum them to the target, nums[i] + nums[j] == target
                if (nums[j] == target - nums[i]) {
                    // return the the indeces that add up, return i, j (could be multiple)
                    return new int[] { i, j };
                }
            }
        }      
        throw new IllegalArgumentException("No two sums");
    }

    /* time & space (to store complements) complexity O(n), lookups O(1) */
    static int[] twoSumTwoPassHashTable(int[] nums, int target) {
        /* quick lookups time tradeoff for space complexity */
        Map<Integer, Integer> map = new HashMap<>();
        /* add each elements value and index to table */
        for (int i = 0; i < nums.length; i++) {         
            map.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
           /* check if each elements complement exists in table */
            int complement = target - nums[i];
            if (map.containsKey(complement) && map.get(complement) != i) {
                return new int[] {i, map.get(complement )};
            }
        }
        throw new IllegalArgumentException("No two sum solution");
    }

    /* time and space complexity O(n), lookup O(1) */
    static int[] twoSumOnePassHashTable(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        /* iterate while inserting elements into table */
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            /* check if currents element already exists in table */
            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }
            map.put(nums[i], i);
        }
        throw new IllegalArgumentException("No two sum solution");
    }
    public static void main(String[] args) {
        int num = 8;
        int[] arr = {1, 3, 7, 9, 11, 9, 2, 4, 5, 10 };
        System.out.print(twoSumOnePassHashTable(arr, num));
    }
}