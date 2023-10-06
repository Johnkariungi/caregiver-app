class PrintStringChar {
    static void printStrCharRecursive(String str) {
        /* base case */
        if (str.isEmpty() || str.length() == 0) return;
        /* print 1st char */
        System.out.print(str.charAt(0));
        System.out.println(printStrCharRecursive(str.replace(0, 1)));
    }

    static void printStrIteratively(String str) {
        /* base case */
        if (str.isEmpty() || str.length() == 0) return;
        /* loop through once */
        for (int i = 0; i < str.length() -1; i++) {
            System.out.println("Char " + i + " is " + str.charAt(i));
        }
    }

    public static void main(String[] args) {
        String str = "The quick brown fox jumped over the lazy dog.";
        printStrCharRecursive(str);
    }
}