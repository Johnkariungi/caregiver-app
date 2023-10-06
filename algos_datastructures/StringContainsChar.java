class StringContainsChar { /* linear search with brute force with recursion */
    public static boolean isCharInStr(String s, char c) {
        if (s.length() == 0)
            return false;
        else {
            return s.charAt(0) == c || isCharInStr(s.substring(1), c); /* returns true */
        }
    }

    public static void main(String[] args) {
        String s = "Hello";
        System.out.println(isCharInStr(s, 'a'));
    }
}