class ReverseString {
    /* runtime O(N) space complexity O(N) */
    static String ReverseStringIterativley(String str) {
        /* base case */
        if (str.isEmpty() || str.length() == 0) return "";

        char[] strToChar = str.toCharArray();
        /* better than concatination of strings and affects performance */
        StringBuilder reverseStr = new StringBuilder();

        for (int i = strToChar.length - 1; i >= 0; i--) {
            reverseStr.append(strToChar[i]); 
        }
        return reverseStr.toString();
    }

    static String ReverseStringRecursion(String str) {
        /* base case */
        if (str.isEmpty() || str.length() == 0) return "";     
        return ReverseStringRecursion(str.substring(1)) + str.charAt(0);
    }
    public static void main(String[] args) {
        String str = "Hello";
        System.out.print(ReverseStringIterativley(str));
    }
}