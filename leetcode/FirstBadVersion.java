class FirstBadVersion {

    static int firstBadVersionBinarySearchMod(int n) {
        int left = 1;
        int right = n;

        while (left < right) {
            int mid = left + ((right - left) / 2);
            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    static int firstBadVersionBinarySearchOrig(int n) { /* divide and conqour alogo */
        int[] arr = new int[n];
        int left = arr[0];
        int right = arr.length - 1;      

        while (arr != null && left <= right) {
            int mid = left + ((right - left) / 2);

            /* check if n is present in mid */
            if (arr[mid] == n)
                return mid;

            /* if greater, ignore left half */
            if (arr[mid] < n)
                left = mid + 1;
            else /* it's smaller */
                right = mid - 1;        
        }
        return -1;
    }

    static int firstBadVersionLinearScan(int n) {
        for (int i = 1; i < n; i++) {
            if (isBadVersion(i)){
                return i;
            }
        }
        return n;
    }

    static boolean isBadVersion(int version) {
        int badVersion = 3;
        if (badVersion < version) {
            return false;
        }
        return true;
    }
    public static void main(String[] args) {
        int version = 5;
        System.out.println(firstBadVersionBinarySearchMod(version));
        System.out.println(isBadVersion(version));
    }
}