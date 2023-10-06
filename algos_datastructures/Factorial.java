class Factorial {
    static int IterativeFactorial(int x) {
        int retVal = 1;
        for (int i = x; i > 0; i--) {
            retVal *= i;
        }
        return retVal;
    }

    static int RecursiveFactorial(int x) {
        /* base case */
        if (x == 0) return 1;
        /* recursive case */
        return x * RecursiveFactorial(x -1);
    }

    public static void main(String[] args) {
        int x = 6;
        System.out.print(RecursiveFactorial(x));
    }
}