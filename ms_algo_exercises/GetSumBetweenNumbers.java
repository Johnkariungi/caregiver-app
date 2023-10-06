import java.util.HashMap;
import java.util.Map;

class GetSumBetweenNumbers {
    static int getSumBetweenNumbers(int min, int max) {
        int sum = 0;
        if (min > max) return 0;
        for (int i = min; i <= max; i++) {
            sum += i;      
        }
        return sum;
    }

    static int getSumBtwnNumsRecusive(int min, int max) {
        int sum = 0;
        Map<Integer, Integer> map = new HashMap<>();
        if (min > max) return 0;
        for (int i = min; i <= max; i++) {
            sum += i;
            map.put(i, sum);
        }
       // return getSumBetweenNumbers(min, map.get(sum));
    }

    public static void main(String[] args) {
        int min = 1;
        int max = 20;
        System.out.println(getSumBtwnNumsRecusive(min, max));
    }
}