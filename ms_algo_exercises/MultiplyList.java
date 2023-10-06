import java.util.ArrayList;
import java.util.List;

class MultiplyList {
    static int multiplyListIteration(List<Integer> intList) {
       // if (intList.isEmpty() || intList.size() == 0) return 0;
        int product = 1;
        for (Integer i : intList) {
            product *= i;// * i;
        }
        return product;
    }

    static int multiplyListRecursiveDivideConquer(List<Integer> intList) {
        int left = 0;
        int right = intList.size();
        int mid = left + (left + right) / 2;

        while (left < right) {
            if (left < mid) {
                left = mid + 1; // start with upper half
            }
            if (right < mid) {
                right = mid - 1; // start with lower half
            }
        }
    }

    public static void main(String[] args) {
        List<Integer> listInt = new ArrayList<>();
        listInt.add(1);
        listInt.add(2);
        listInt.add(3);
        listInt.add(4);
        System.out.println(listInt);
        System.out.println(multiplyListIteration(listInt));
    }
}