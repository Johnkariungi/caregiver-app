import java.util.HashSet;

class IsFirstCharRepeated {

    static boolean IsFirstCharRepeatedBruteForceLinearSearch(String str) {
        /* base case */
        if (str.isEmpty() || str.length() == 0) return false;
        
        String strToLower = str.toLowerCase();
        char[] strToChar = strToLower.toCharArray();

         /* use HashSet to check repeat values */
         /* When any character appears more than once, hash key value is increment by 1 */
        HashSet<Character> set = new HashSet<>();

        for (int i = 0; i <= strToChar.length - 1; i++) {
            char c = strToChar[i];
            /* Scan each character of input string */ 
            if (set.contains(c)) {
                return true;
            } else {
            /* insert values to each keys in the hash */
                set.add(c);
            }
        }
        return false;
    }
    public static void main(String[] args) {
        String str = "Helo";
        System.out.println(IsFirstCharRepeatedBruteForceLinearSearch(str));
    }
}