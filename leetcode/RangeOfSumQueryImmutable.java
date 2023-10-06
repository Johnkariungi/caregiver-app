import java.util.HashMap;
import java.util.Map;

class RangeOfSumQueryImmutable {
    
    static int sumOfElementsBtwnIndicesBruteForce(int[] arr, int x, int y) {
        int sum = 0;
        /* base cases */
        if (arr == null || arr.length == 0) return 0;
        /* loop through elements */
        for (int i = x; i <= y; i++) {
            sum += arr[i];
        }
        return sum;
    }

    static int sumOfElementsBtwnIndicesCaching(int[]arr, int x, int y) {    
        int sum = 0; /* return the sum of the range */
        Map<Pair<Integer, Integer>, Integer> map = new HashMap<>();
        for (int i = x; i <= y; i++) {
            sum += arr[i];
            map.put(Pair.create(arr[i], i), sum);
        }
        return map.get(Pair.create(x, y));
    }

    public static void main(String[] args) {
        int[] nums = { -2, 0, 3, -5, 2, -1 };
        System.out.println(sumOfElementsBtwnIndicesCaching(nums, 0, 5));
    }
}