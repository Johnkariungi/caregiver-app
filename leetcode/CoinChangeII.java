class CoinChangeII {

    /** anount and coins is the denomination */
    static int CoinChange(int amount, int[] coins) {
        /** initiate No Combinations array */
        int[] noCombinations = new int [amount + 1];
        
        /** base cases, no amount or coins == 0 */
        noCombinations[0] = 1;

        for (int coin : coins) {
            for (int i = coin; i < amount + 1; i++) {
                /** compute the number of combinatios in a recursive way */
                noCombinations[i] += noCombinations[i - coin];
            }
        }
        return noCombinations[amount];
    }
    public static void main(String[] args) {
        int amount = 5;
        /**
         * 5=5
         * 5=2+2+1
         * 5=2+1+1+1
         * 5=1+1+1+1+1
         */
        int[] coins = {1, 2, 5};
        System.out.println(CoinChange(amount, coins));
    }
}