class SubarrayWithGivenSum {

    public static int subarraySum(int[] arr, int sum) {
        /** error checks */
        //if (arr == Null || arr.length == 0) return NullPointerException;
       // if (arr.length == 1) return arr[0];

        /** track the current and start */
        int curr_sum = arr[0], start = 0;
        /** loop through elements in array */
        for (int i = 1; i <= arr.length; i++) {
            /** if curr_sum exceeds sum, remove starting elements */
            while (curr_sum > sum && start < i-1) {
                curr_sum -= arr[start];
                start++;
            }
            /** if curr == sum, return true */
            if (curr_sum == sum) {
                int p = i-1; /** keep looping till fin */
                System.out.println("Sum found between indexes " + start + " and " + p);
                return 1; /** good return */
            }
            /** add element to current sum */
            if (i < arr.length) curr_sum += arr[i];
        }
        /** otherwise not found */
        System.out.println("No subarray not found");
        return 0;
    }
    public static void main(String[] args) {
        int[] arr = { 15, 2, 4, 8, 9, 5, 10, 23 };
        int sum = 23;
        subarraySum(arr, sum);
    }
}